.class public final Lkx1;
.super LA;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V
    .locals 0

    iput p2, p0, Lkx1;->c:I

    invoke-direct {p0, p1}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    return-void
.end method

.method private final F0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "markerHeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x29

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x28

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "meetOrSlice"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x27

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x26

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x25

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x24

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "vbWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "markerWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "markerUnits"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "align"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "refY"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "refX"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "minY"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "minX"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_1e
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto/16 :goto_0

    :cond_1e
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_1f
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_20
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto/16 :goto_0

    :cond_20
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_21
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto/16 :goto_0

    :cond_21
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_22
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto :goto_0

    :cond_22
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_23
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto :goto_0

    :cond_23
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_24
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto :goto_0

    :cond_24
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_25
    const-string v1, "orient"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto :goto_0

    :cond_25
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_26
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    goto :goto_0

    :cond_26
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_27
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    goto :goto_0

    :cond_27
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_28
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_0

    :cond_28
    move v4, v2

    goto :goto_0

    :sswitch_29
    const-string v1, "vbHeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_29

    goto :goto_0

    :cond_29
    move v4, v3

    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setMarkerHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_2
    check-cast v0, Lzx1;

    if-nez p3, :cond_2a

    goto :goto_1

    :cond_2a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, Lzx1;->setMeetOrSlice(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, Lzx1;

    if-nez p3, :cond_2b

    goto :goto_2

    :cond_2b
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, Lzx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_4
    check-cast v0, Lzx1;

    if-nez p3, :cond_2c

    goto :goto_3

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_3
    invoke-interface {v0, p1, v3}, Lzx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, Lzx1;

    if-nez p3, :cond_2d

    goto :goto_4

    :cond_2d
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v6}, Lzx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_6
    check-cast v0, Lzx1;

    if-nez p3, :cond_2e

    goto :goto_5

    :cond_2e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, Lzx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_7
    check-cast v0, Lzx1;

    if-nez p3, :cond_2f

    goto :goto_6

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, Lzx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_8
    check-cast v0, Lzx1;

    if-nez p3, :cond_30

    goto :goto_7

    :cond_30
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, Lzx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, Lzx1;

    if-nez p3, :cond_31

    goto :goto_8

    :cond_31
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_8
    invoke-interface {v0, p1, v5}, Lzx1;->setVbWidth(Landroid/view/View;F)V

    return-void

    :pswitch_c
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setMarkerWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_d
    check-cast v0, Lzx1;

    if-nez p3, :cond_32

    goto :goto_9

    :cond_32
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v6}, Lzx1;->setMarkerUnits(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, Lzx1;

    if-nez p3, :cond_33

    goto :goto_a

    :cond_33
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, Lzx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_f
    check-cast v0, Lzx1;

    if-nez p3, :cond_34

    goto :goto_b

    :cond_34
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_b
    invoke-interface {v0, p1, v3}, Lzx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_10
    check-cast v0, Lzx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lzx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_11
    check-cast v0, Lzx1;

    if-nez p3, :cond_35

    goto :goto_c

    :cond_35
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v6}, Lzx1;->setAlign(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, Lzx1;

    if-nez p3, :cond_36

    goto :goto_d

    :cond_36
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_d
    invoke-interface {v0, p1, v5}, Lzx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_13
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setRefY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_14
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setRefX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_15
    check-cast v0, Lzx1;

    if-nez p3, :cond_37

    goto :goto_e

    :cond_37
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_e
    invoke-interface {v0, p1, v6}, Lzx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_16
    check-cast v0, Lzx1;

    if-nez p3, :cond_38

    goto :goto_f

    :cond_38
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, Lzx1;->setMinY(Landroid/view/View;F)V

    return-void

    :pswitch_17
    check-cast v0, Lzx1;

    if-nez p3, :cond_39

    goto :goto_10

    :cond_39
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_10
    invoke-interface {v0, p1, v5}, Lzx1;->setMinX(Landroid/view/View;F)V

    return-void

    :pswitch_18
    check-cast v0, Lzx1;

    if-nez p3, :cond_3a

    goto :goto_11

    :cond_3a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, Lzx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_19
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1a
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1b
    check-cast v0, Lzx1;

    if-nez p3, :cond_3b

    goto :goto_12

    :cond_3b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_12
    invoke-interface {v0, p1, v5}, Lzx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_1c
    check-cast v0, Lzx1;

    if-nez p3, :cond_3c

    goto :goto_13

    :cond_3c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_13
    invoke-interface {v0, p1, v1}, Lzx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1d
    check-cast v0, Lzx1;

    if-nez p3, :cond_3d

    goto :goto_14

    :cond_3d
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, Lzx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1e
    check-cast v0, Lzx1;

    if-nez p3, :cond_3e

    goto :goto_15

    :cond_3e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_15
    invoke-interface {v0, p1, v1}, Lzx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1f
    check-cast v0, Lzx1;

    if-nez p3, :cond_3f

    goto :goto_16

    :cond_3f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_16
    invoke-interface {v0, p1, v2}, Lzx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_20
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_21
    check-cast v0, Lzx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lzx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_22
    check-cast v0, Lzx1;

    if-nez p3, :cond_40

    goto :goto_17

    :cond_40
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_17
    invoke-interface {v0, p1, v6}, Lzx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_23
    check-cast v0, Lzx1;

    if-nez p3, :cond_41

    goto :goto_18

    :cond_41
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_18
    invoke-interface {v0, p1, v6}, Lzx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_24
    check-cast v0, Lzx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lzx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_25
    check-cast v0, Lzx1;

    if-nez p3, :cond_42

    goto :goto_19

    :cond_42
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_19
    invoke-interface {v0, p1, v6}, Lzx1;->setOrient(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_26
    check-cast v0, Lzx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lzx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_27
    if-nez p3, :cond_43

    goto :goto_1a

    :cond_43
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_1a
    invoke-virtual {v0, p1, v1}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_28
    check-cast v0, Lzx1;

    if-nez p3, :cond_44

    goto :goto_1b

    :cond_44
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_1b
    invoke-interface {v0, p1, v6}, Lzx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_29
    check-cast v0, Lzx1;

    if-nez p3, :cond_45

    goto :goto_1c

    :cond_45
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_1c
    invoke-interface {v0, p1, v5}, Lzx1;->setVbHeight(Landroid/view/View;F)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x5d75250d -> :sswitch_29
        -0x4bf73488 -> :sswitch_28
        -0x4b8807f5 -> :sswitch_27
        -0x4072683f -> :sswitch_26
        -0x3c1e57bb -> :sswitch_25
        -0x3b3da15f -> :sswitch_24
        -0x37a9a5bf -> :sswitch_23
        -0x37a98852 -> :sswitch_22
        -0x352a89c8 -> :sswitch_21
        -0x2bc67c59 -> :sswitch_20
        -0x2b7578e1 -> :sswitch_1f
        -0x18d3d54d -> :sswitch_1e
        -0x117e564a -> :sswitch_1d
        -0x3330ef8 -> :sswitch_1c
        -0x2a83503 -> :sswitch_1b
        0x2ff583 -> :sswitch_1a
        0x300c4f -> :sswitch_19
        0x3306ec -> :sswitch_18
        0x332446 -> :sswitch_17
        0x332447 -> :sswitch_16
        0x337a8b -> :sswitch_15
        0x355a25 -> :sswitch_14
        0x355a26 -> :sswitch_13
        0x4b3162e -> :sswitch_12
        0x5899705 -> :sswitch_11
        0x5a72f63 -> :sswitch_10
        0x63a48b4 -> :sswitch_f
        0xcf0d448 -> :sswitch_e
        0xd0a6755 -> :sswitch_d
        0xd243dac -> :sswitch_c
        0xe557a7a -> :sswitch_b
        0x15caa0f0 -> :sswitch_a
        0x17f096af -> :sswitch_9
        0x36b25395 -> :sswitch_8
        0x36b3866c -> :sswitch_7
        0x3d3f8e06 -> :sswitch_6
        0x63a518c2 -> :sswitch_5
        0x6ab59576 -> :sswitch_4
        0x6e2146f6 -> :sswitch_3
        0x71baeb28 -> :sswitch_2
        0x72aeea6e -> :sswitch_1
        0x7d947e01 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final G0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "maskContentUnits"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x24

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "maskType"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "width"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_14
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "maskUnits"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_1e
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_0

    :cond_1e
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_1f
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_0

    :cond_1f
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_20
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_0

    :cond_20
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_21
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto :goto_0

    :cond_21
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_22
    const-string v1, "height"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto :goto_0

    :cond_22
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_23
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto :goto_0

    :cond_23
    move v4, v2

    goto :goto_0

    :sswitch_24
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto :goto_0

    :cond_24
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LBx1;

    if-nez p3, :cond_25

    goto :goto_1

    :cond_25
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LBx1;->setMaskContentUnits(Landroid/view/View;I)V

    return-void

    :pswitch_1
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_2
    check-cast v0, LBx1;

    if-nez p3, :cond_26

    goto :goto_2

    :cond_26
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LBx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, LBx1;

    if-nez p3, :cond_27

    goto :goto_3

    :cond_27
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_3
    invoke-interface {v0, p1, v3}, LBx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_4
    check-cast v0, LBx1;

    if-nez p3, :cond_28

    goto :goto_4

    :cond_28
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v6}, LBx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v0, LBx1;

    if-nez p3, :cond_29

    goto :goto_5

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LBx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LBx1;

    if-nez p3, :cond_2a

    goto :goto_6

    :cond_2a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, LBx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_7
    check-cast v0, LBx1;

    if-nez p3, :cond_2b

    goto :goto_7

    :cond_2b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LBx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_9
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LBx1;

    if-nez p3, :cond_2c

    goto :goto_8

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, LBx1;->setMaskType(Landroid/view/View;I)V

    return-void

    :pswitch_b
    check-cast v0, LBx1;

    if-nez p3, :cond_2d

    goto :goto_9

    :cond_2d
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v6}, LBx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_c
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_d
    check-cast v0, LBx1;

    if-nez p3, :cond_2e

    goto :goto_a

    :cond_2e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_a
    invoke-interface {v0, p1, v3}, LBx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_e
    check-cast v0, LBx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LBx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_f
    check-cast v0, LBx1;

    if-nez p3, :cond_2f

    goto :goto_b

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_b
    invoke-interface {v0, p1, v1}, LBx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_10
    check-cast v0, LBx1;

    if-nez p3, :cond_30

    goto :goto_c

    :cond_30
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v6}, LBx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_11
    check-cast v0, LBx1;

    if-nez p3, :cond_31

    goto :goto_d

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_d
    invoke-interface {v0, p1, v6}, LBx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_13
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_14
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_15
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_16
    check-cast v0, LBx1;

    if-nez p3, :cond_32

    goto :goto_e

    :cond_32
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_e
    invoke-interface {v0, p1, v1}, LBx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_17
    check-cast v0, LBx1;

    if-nez p3, :cond_33

    goto :goto_f

    :cond_33
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, LBx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_18
    check-cast v0, LBx1;

    if-nez p3, :cond_34

    goto :goto_10

    :cond_34
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_10
    invoke-interface {v0, p1, v3}, LBx1;->setMaskUnits(Landroid/view/View;I)V

    return-void

    :pswitch_19
    check-cast v0, LBx1;

    if-nez p3, :cond_35

    goto :goto_11

    :cond_35
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, LBx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    check-cast v0, LBx1;

    if-nez p3, :cond_36

    goto :goto_12

    :cond_36
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_12
    invoke-interface {v0, p1, v5}, LBx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1b
    check-cast v0, LBx1;

    if-nez p3, :cond_37

    goto :goto_13

    :cond_37
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_13
    invoke-interface {v0, p1, v2}, LBx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_1c
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1d
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1e
    check-cast v0, LBx1;

    if-nez p3, :cond_38

    goto :goto_14

    :cond_38
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, LBx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1f
    check-cast v0, LBx1;

    if-nez p3, :cond_39

    goto :goto_15

    :cond_39
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_15
    invoke-interface {v0, p1, v6}, LBx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_20
    check-cast v0, LBx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LBx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_21
    check-cast v0, LBx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LBx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_22
    check-cast v0, LBx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LBx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_23
    if-nez p3, :cond_3a

    goto :goto_16

    :cond_3a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_16
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_24
    check-cast v0, LBx1;

    if-nez p3, :cond_3b

    goto :goto_17

    :cond_3b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_17
    invoke-interface {v0, p1, v6}, LBx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4bf73488 -> :sswitch_24
        -0x4b8807f5 -> :sswitch_23
        -0x48c76ed9 -> :sswitch_22
        -0x4072683f -> :sswitch_21
        -0x3b3da15f -> :sswitch_20
        -0x37a9a5bf -> :sswitch_1f
        -0x37a98852 -> :sswitch_1e
        -0x352a89c8 -> :sswitch_1d
        -0x2bc67c59 -> :sswitch_1c
        -0x2b7578e1 -> :sswitch_1b
        -0x18d3d54d -> :sswitch_1a
        -0x117e564a -> :sswitch_19
        -0x3a62c1d -> :sswitch_18
        -0x3330ef8 -> :sswitch_17
        -0x2a83503 -> :sswitch_16
        0x78 -> :sswitch_15
        0x79 -> :sswitch_14
        0x2ff583 -> :sswitch_13
        0x300c4f -> :sswitch_12
        0x3306ec -> :sswitch_11
        0x337a8b -> :sswitch_10
        0x4b3162e -> :sswitch_f
        0x5a72f63 -> :sswitch_e
        0x63a48b4 -> :sswitch_d
        0x6be2dc6 -> :sswitch_c
        0xcf0d448 -> :sswitch_b
        0x1065b446 -> :sswitch_a
        0x15caa0f0 -> :sswitch_9
        0x17f096af -> :sswitch_8
        0x36b25395 -> :sswitch_7
        0x36b3866c -> :sswitch_6
        0x3d3f8e06 -> :sswitch_5
        0x63a518c2 -> :sswitch_4
        0x6ab59576 -> :sswitch_3
        0x6e2146f6 -> :sswitch_2
        0x72aeea6e -> :sswitch_1
        0x79746f82 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final H0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "d"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto :goto_0

    :cond_14
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_15
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_0

    :cond_15
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_16
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto :goto_0

    :cond_16
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_17
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_0

    :cond_17
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_18
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_0

    :cond_18
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_19
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1a
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    move v4, v2

    goto :goto_0

    :sswitch_1b
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_0

    :cond_1b
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LCx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LCx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LCx1;

    if-nez p3, :cond_1c

    goto :goto_1

    :cond_1c
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LCx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LCx1;

    if-nez p3, :cond_1d

    goto :goto_2

    :cond_1d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LCx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LCx1;

    if-nez p3, :cond_1e

    goto :goto_3

    :cond_1e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, LCx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LCx1;

    if-nez p3, :cond_1f

    goto :goto_4

    :cond_1f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, LCx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, LCx1;

    if-nez p3, :cond_20

    goto :goto_5

    :cond_20
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LCx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LCx1;

    if-nez p3, :cond_21

    goto :goto_6

    :cond_21
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v6}, LCx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, LCx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LCx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_8
    check-cast v0, LCx1;

    if-nez p3, :cond_22

    goto :goto_7

    :cond_22
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LCx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, LCx1;

    if-nez p3, :cond_23

    goto :goto_8

    :cond_23
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, LCx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_a
    check-cast v0, LCx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LCx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_b
    check-cast v0, LCx1;

    if-nez p3, :cond_24

    goto :goto_9

    :cond_24
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_9
    invoke-interface {v0, p1, v1}, LCx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_c
    check-cast v0, LCx1;

    if-nez p3, :cond_25

    goto :goto_a

    :cond_25
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, LCx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_d
    check-cast v0, LCx1;

    if-nez p3, :cond_26

    goto :goto_b

    :cond_26
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LCx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, LCx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LCx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_f
    check-cast v0, LCx1;

    if-nez p3, :cond_27

    goto :goto_c

    :cond_27
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v6}, LCx1;->setD(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_10
    check-cast v0, LCx1;

    if-nez p3, :cond_28

    goto :goto_d

    :cond_28
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_d
    invoke-interface {v0, p1, v1}, LCx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_11
    check-cast v0, LCx1;

    if-nez p3, :cond_29

    goto :goto_e

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_e
    invoke-interface {v0, p1, v5}, LCx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_12
    check-cast v0, LCx1;

    if-nez p3, :cond_2a

    goto :goto_f

    :cond_2a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_f
    invoke-interface {v0, p1, v6}, LCx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_13
    check-cast v0, LCx1;

    if-nez p3, :cond_2b

    goto :goto_10

    :cond_2b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_10
    invoke-interface {v0, p1, v5}, LCx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_14
    check-cast v0, LCx1;

    if-nez p3, :cond_2c

    goto :goto_11

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_11
    invoke-interface {v0, p1, v2}, LCx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_15
    check-cast v0, LCx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LCx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_16
    check-cast v0, LCx1;

    if-nez p3, :cond_2d

    goto :goto_12

    :cond_2d
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, LCx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_17
    check-cast v0, LCx1;

    if-nez p3, :cond_2e

    goto :goto_13

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v6}, LCx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_18
    check-cast v0, LCx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LCx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_19
    check-cast v0, LCx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LCx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1a
    if-nez p3, :cond_2f

    goto :goto_14

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_14
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1b
    check-cast v0, LCx1;

    if-nez p3, :cond_30

    goto :goto_15

    :cond_30
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_15
    invoke-interface {v0, p1, v6}, LCx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4bf73488 -> :sswitch_1b
        -0x4b8807f5 -> :sswitch_1a
        -0x4072683f -> :sswitch_19
        -0x3b3da15f -> :sswitch_18
        -0x37a9a5bf -> :sswitch_17
        -0x37a98852 -> :sswitch_16
        -0x352a89c8 -> :sswitch_15
        -0x2b7578e1 -> :sswitch_14
        -0x18d3d54d -> :sswitch_13
        -0x117e564a -> :sswitch_12
        -0x3330ef8 -> :sswitch_11
        -0x2a83503 -> :sswitch_10
        0x64 -> :sswitch_f
        0x2ff583 -> :sswitch_e
        0x3306ec -> :sswitch_d
        0x337a8b -> :sswitch_c
        0x4b3162e -> :sswitch_b
        0x5a72f63 -> :sswitch_a
        0x63a48b4 -> :sswitch_9
        0xcf0d448 -> :sswitch_8
        0x17f096af -> :sswitch_7
        0x36b25395 -> :sswitch_6
        0x36b3866c -> :sswitch_5
        0x3d3f8e06 -> :sswitch_4
        0x63a518c2 -> :sswitch_3
        0x6ab59576 -> :sswitch_2
        0x6e2146f6 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final I0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x2a

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "meetOrSlice"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x29

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x28

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x27

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x26

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x25

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x24

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "patternTransform"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "vbWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "width"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "align"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "minY"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "minX"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_18
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "patternContentUnits"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "patternUnits"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_1e
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto/16 :goto_0

    :cond_1e
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_1f
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_20
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto/16 :goto_0

    :cond_20
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_21
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto/16 :goto_0

    :cond_21
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_22
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto/16 :goto_0

    :cond_22
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_23
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto :goto_0

    :cond_23
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_24
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto :goto_0

    :cond_24
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_25
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto :goto_0

    :cond_25
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_26
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    goto :goto_0

    :cond_26
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_27
    const-string v1, "height"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    goto :goto_0

    :cond_27
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_28
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_0

    :cond_28
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_29
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_29

    goto :goto_0

    :cond_29
    move v4, v2

    goto :goto_0

    :sswitch_2a
    const-string v1, "vbHeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2a

    goto :goto_0

    :cond_2a
    move v4, v3

    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LDx1;

    if-nez p3, :cond_2b

    goto :goto_1

    :cond_2b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LDx1;->setMeetOrSlice(Landroid/view/View;I)V

    return-void

    :pswitch_2
    check-cast v0, LDx1;

    if-nez p3, :cond_2c

    goto :goto_2

    :cond_2c
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LDx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, LDx1;

    if-nez p3, :cond_2d

    goto :goto_3

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_3
    invoke-interface {v0, p1, v3}, LDx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_4
    check-cast v0, LDx1;

    if-nez p3, :cond_2e

    goto :goto_4

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v6}, LDx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v0, LDx1;

    if-nez p3, :cond_2f

    goto :goto_5

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LDx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LDx1;

    if-nez p3, :cond_30

    goto :goto_6

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, LDx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_7
    check-cast v0, LDx1;

    if-nez p3, :cond_31

    goto :goto_7

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LDx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, LDx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LDx1;->setPatternTransform(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_9
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, LDx1;

    if-nez p3, :cond_32

    goto :goto_8

    :cond_32
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_8
    invoke-interface {v0, p1, v5}, LDx1;->setVbWidth(Landroid/view/View;F)V

    return-void

    :pswitch_c
    check-cast v0, LDx1;

    if-nez p3, :cond_33

    goto :goto_9

    :cond_33
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v6}, LDx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_d
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_e
    check-cast v0, LDx1;

    if-nez p3, :cond_34

    goto :goto_a

    :cond_34
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_a
    invoke-interface {v0, p1, v3}, LDx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_f
    check-cast v0, LDx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LDx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_10
    check-cast v0, LDx1;

    if-nez p3, :cond_35

    goto :goto_b

    :cond_35
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LDx1;->setAlign(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_11
    check-cast v0, LDx1;

    if-nez p3, :cond_36

    goto :goto_c

    :cond_36
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_c
    invoke-interface {v0, p1, v5}, LDx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_12
    check-cast v0, LDx1;

    if-nez p3, :cond_37

    goto :goto_d

    :cond_37
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_d
    invoke-interface {v0, p1, v6}, LDx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_13
    check-cast v0, LDx1;

    if-nez p3, :cond_38

    goto :goto_e

    :cond_38
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_e
    invoke-interface {v0, p1, v5}, LDx1;->setMinY(Landroid/view/View;F)V

    return-void

    :pswitch_14
    check-cast v0, LDx1;

    if-nez p3, :cond_39

    goto :goto_f

    :cond_39
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, LDx1;->setMinX(Landroid/view/View;F)V

    return-void

    :pswitch_15
    check-cast v0, LDx1;

    if-nez p3, :cond_3a

    goto :goto_10

    :cond_3a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_10
    invoke-interface {v0, p1, v6}, LDx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_16
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_17
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_18
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_19
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1a
    check-cast v0, LDx1;

    if-nez p3, :cond_3b

    goto :goto_11

    :cond_3b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_11
    invoke-interface {v0, p1, v5}, LDx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_1b
    check-cast v0, LDx1;

    if-nez p3, :cond_3c

    goto :goto_12

    :cond_3c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_12
    invoke-interface {v0, p1, v1}, LDx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1c
    check-cast v0, LDx1;

    if-nez p3, :cond_3d

    goto :goto_13

    :cond_3d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_13
    invoke-interface {v0, p1, v3}, LDx1;->setPatternContentUnits(Landroid/view/View;I)V

    return-void

    :pswitch_1d
    check-cast v0, LDx1;

    if-nez p3, :cond_3e

    goto :goto_14

    :cond_3e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_14
    invoke-interface {v0, p1, v3}, LDx1;->setPatternUnits(Landroid/view/View;I)V

    return-void

    :pswitch_1e
    check-cast v0, LDx1;

    if-nez p3, :cond_3f

    goto :goto_15

    :cond_3f
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_15
    invoke-interface {v0, p1, v6}, LDx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1f
    check-cast v0, LDx1;

    if-nez p3, :cond_40

    goto :goto_16

    :cond_40
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_16
    invoke-interface {v0, p1, v1}, LDx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_20
    check-cast v0, LDx1;

    if-nez p3, :cond_41

    goto :goto_17

    :cond_41
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_17
    invoke-interface {v0, p1, v2}, LDx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_21
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_22
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_23
    check-cast v0, LDx1;

    if-nez p3, :cond_42

    goto :goto_18

    :cond_42
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_18
    invoke-interface {v0, p1, v6}, LDx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_24
    check-cast v0, LDx1;

    if-nez p3, :cond_43

    goto :goto_19

    :cond_43
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_19
    invoke-interface {v0, p1, v6}, LDx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_25
    check-cast v0, LDx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LDx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_26
    check-cast v0, LDx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LDx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_27
    check-cast v0, LDx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LDx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_28
    if-nez p3, :cond_44

    goto :goto_1a

    :cond_44
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_1a
    invoke-virtual {v0, p1, v1}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_29
    check-cast v0, LDx1;

    if-nez p3, :cond_45

    goto :goto_1b

    :cond_45
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_1b
    invoke-interface {v0, p1, v6}, LDx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2a
    check-cast v0, LDx1;

    if-nez p3, :cond_46

    goto :goto_1c

    :cond_46
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_1c
    invoke-interface {v0, p1, v5}, LDx1;->setVbHeight(Landroid/view/View;F)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5d75250d -> :sswitch_2a
        -0x4bf73488 -> :sswitch_29
        -0x4b8807f5 -> :sswitch_28
        -0x48c76ed9 -> :sswitch_27
        -0x4072683f -> :sswitch_26
        -0x3b3da15f -> :sswitch_25
        -0x37a9a5bf -> :sswitch_24
        -0x37a98852 -> :sswitch_23
        -0x352a89c8 -> :sswitch_22
        -0x2bc67c59 -> :sswitch_21
        -0x2b7578e1 -> :sswitch_20
        -0x18d3d54d -> :sswitch_1f
        -0x117e564a -> :sswitch_1e
        -0xc62ca41 -> :sswitch_1d
        -0x7ab81da -> :sswitch_1c
        -0x3330ef8 -> :sswitch_1b
        -0x2a83503 -> :sswitch_1a
        0x78 -> :sswitch_19
        0x79 -> :sswitch_18
        0x2ff583 -> :sswitch_17
        0x300c4f -> :sswitch_16
        0x3306ec -> :sswitch_15
        0x332446 -> :sswitch_14
        0x332447 -> :sswitch_13
        0x337a8b -> :sswitch_12
        0x4b3162e -> :sswitch_11
        0x5899705 -> :sswitch_10
        0x5a72f63 -> :sswitch_f
        0x63a48b4 -> :sswitch_e
        0x6be2dc6 -> :sswitch_d
        0xcf0d448 -> :sswitch_c
        0xe557a7a -> :sswitch_b
        0x15caa0f0 -> :sswitch_a
        0x17f096af -> :sswitch_9
        0x2c7fa1bc -> :sswitch_8
        0x36b25395 -> :sswitch_7
        0x36b3866c -> :sswitch_6
        0x3d3f8e06 -> :sswitch_5
        0x63a518c2 -> :sswitch_4
        0x6ab59576 -> :sswitch_3
        0x6e2146f6 -> :sswitch_2
        0x71baeb28 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final J0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v3, 0x14

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "gradientTransform"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v3, 0x13

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v3, 0x12

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v3, 0x11

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v3, 0x10

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v3, 0xf

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "gradient"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v3, 0xe

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v3, 0xd

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v3, 0xc

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "ry"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v3, 0xb

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "rx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v3, 0xa

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "fy"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v3, 0x9

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "fx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v3, 0x8

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "cy"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_0

    :cond_d
    const/4 v3, 0x7

    goto :goto_0

    :sswitch_e
    const-string v1, "cx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto :goto_0

    :cond_e
    const/4 v3, 0x6

    goto :goto_0

    :sswitch_f
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_0

    :cond_f
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_10
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_0

    :cond_10
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_11
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_0

    :cond_11
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_12
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto :goto_0

    :cond_12
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_13
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto :goto_0

    :cond_13
    const/4 v3, 0x1

    goto :goto_0

    :sswitch_14
    const-string v1, "gradientUnits"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto :goto_0

    :cond_14
    move v3, v2

    :goto_0
    const/4 v1, 0x0

    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LEx1;

    if-nez p3, :cond_15

    goto :goto_1

    :cond_15
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_1
    invoke-interface {v0, p1, v2}, LEx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_1
    check-cast v0, LEx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LEx1;->setGradientTransform(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_2
    check-cast v0, LEx1;

    if-nez p3, :cond_16

    goto :goto_2

    :cond_16
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_2
    invoke-interface {v0, p1, v1}, LEx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_3
    check-cast v0, LEx1;

    if-nez p3, :cond_17

    goto :goto_3

    :cond_17
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_3
    invoke-interface {v0, p1, v2}, LEx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_4
    check-cast v0, LEx1;

    if-nez p3, :cond_18

    goto :goto_4

    :cond_18
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v1}, LEx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v0, LEx1;

    if-nez p3, :cond_19

    goto :goto_5

    :cond_19
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_5
    invoke-interface {v0, p1, v1}, LEx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_6
    check-cast v0, LEx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LEx1;->setGradient(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_7
    check-cast v0, LEx1;

    if-nez p3, :cond_1a

    goto :goto_6

    :cond_1a
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v1}, LEx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, LEx1;

    if-nez p3, :cond_1b

    goto :goto_7

    :cond_1b
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v1}, LEx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, LEx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LEx1;->setRy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LEx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LEx1;->setRx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, LEx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LEx1;->setFy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_c
    check-cast v0, LEx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LEx1;->setFx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_d
    check-cast v0, LEx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LEx1;->setCy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_e
    check-cast v0, LEx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LEx1;->setCx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_f
    check-cast v0, LEx1;

    if-nez p3, :cond_1c

    goto :goto_8

    :cond_1c
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_8
    invoke-interface {v0, p1, v1}, LEx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_10
    check-cast v0, LEx1;

    if-nez p3, :cond_1d

    goto :goto_9

    :cond_1d
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v1}, LEx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_11
    check-cast v0, LEx1;

    if-nez p3, :cond_1e

    goto :goto_a

    :cond_1e
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v1}, LEx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, LEx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LEx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_13
    if-nez p3, :cond_1f

    const/high16 p2, 0x3f800000    # 1.0f

    goto :goto_b

    :cond_1f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result p2

    :goto_b
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_14
    check-cast v0, LEx1;

    if-nez p3, :cond_20

    goto :goto_c

    :cond_20
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_c
    invoke-interface {v0, p1, v2}, LEx1;->setGradientUnits(Landroid/view/View;I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x732b91e1 -> :sswitch_14
        -0x4b8807f5 -> :sswitch_13
        -0x4072683f -> :sswitch_12
        -0x37a9a5bf -> :sswitch_11
        -0x37a98852 -> :sswitch_10
        -0x117e564a -> :sswitch_f
        0xc75 -> :sswitch_e
        0xc76 -> :sswitch_d
        0xcd2 -> :sswitch_c
        0xcd3 -> :sswitch_b
        0xe46 -> :sswitch_a
        0xe47 -> :sswitch_9
        0x3306ec -> :sswitch_8
        0x337a8b -> :sswitch_7
        0x557f730 -> :sswitch_6
        0xcf0d448 -> :sswitch_5
        0x36b25395 -> :sswitch_4
        0x36b3866c -> :sswitch_3
        0x63a518c2 -> :sswitch_2
        0x6ca3aa1c -> :sswitch_1
        0x6e2146f6 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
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
    .end packed-switch
.end method

.method private final K0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "width"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "ry"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "rx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_12
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_1a
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_1b
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_0

    :cond_1b
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_1c
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_0

    :cond_1c
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1d
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1e
    const-string v1, "height"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_0

    :cond_1e
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1f
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_0

    :cond_1f
    move v4, v2

    goto :goto_0

    :sswitch_20
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_0

    :cond_20
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LFx1;

    if-nez p3, :cond_21

    goto :goto_1

    :cond_21
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LFx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LFx1;

    if-nez p3, :cond_22

    goto :goto_2

    :cond_22
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LFx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LFx1;

    if-nez p3, :cond_23

    goto :goto_3

    :cond_23
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, LFx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LFx1;

    if-nez p3, :cond_24

    goto :goto_4

    :cond_24
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, LFx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, LFx1;

    if-nez p3, :cond_25

    goto :goto_5

    :cond_25
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LFx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LFx1;

    if-nez p3, :cond_26

    goto :goto_6

    :cond_26
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v6}, LFx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_8
    check-cast v0, LFx1;

    if-nez p3, :cond_27

    goto :goto_7

    :cond_27
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LFx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LFx1;

    if-nez p3, :cond_28

    goto :goto_8

    :cond_28
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, LFx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_b
    check-cast v0, LFx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LFx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_c
    check-cast v0, LFx1;

    if-nez p3, :cond_29

    goto :goto_9

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_9
    invoke-interface {v0, p1, v1}, LFx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_d
    check-cast v0, LFx1;

    if-nez p3, :cond_2a

    goto :goto_a

    :cond_2a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, LFx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, LFx1;

    if-nez p3, :cond_2b

    goto :goto_b

    :cond_2b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LFx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_f
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_10
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setRy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_11
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setRx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_12
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_13
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_14
    check-cast v0, LFx1;

    if-nez p3, :cond_2c

    goto :goto_c

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_c
    invoke-interface {v0, p1, v1}, LFx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_15
    check-cast v0, LFx1;

    if-nez p3, :cond_2d

    goto :goto_d

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_d
    invoke-interface {v0, p1, v5}, LFx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_16
    check-cast v0, LFx1;

    if-nez p3, :cond_2e

    goto :goto_e

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_e
    invoke-interface {v0, p1, v6}, LFx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_17
    check-cast v0, LFx1;

    if-nez p3, :cond_2f

    goto :goto_f

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, LFx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_18
    check-cast v0, LFx1;

    if-nez p3, :cond_30

    goto :goto_10

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_10
    invoke-interface {v0, p1, v2}, LFx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_19
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1a
    check-cast v0, LFx1;

    if-nez p3, :cond_31

    goto :goto_11

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, LFx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1b
    check-cast v0, LFx1;

    if-nez p3, :cond_32

    goto :goto_12

    :cond_32
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, LFx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1c
    check-cast v0, LFx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LFx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1d
    check-cast v0, LFx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LFx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1e
    check-cast v0, LFx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LFx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1f
    if-nez p3, :cond_33

    goto :goto_13

    :cond_33
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_13
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_20
    check-cast v0, LFx1;

    if-nez p3, :cond_34

    goto :goto_14

    :cond_34
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, LFx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4bf73488 -> :sswitch_20
        -0x4b8807f5 -> :sswitch_1f
        -0x48c76ed9 -> :sswitch_1e
        -0x4072683f -> :sswitch_1d
        -0x3b3da15f -> :sswitch_1c
        -0x37a9a5bf -> :sswitch_1b
        -0x37a98852 -> :sswitch_1a
        -0x352a89c8 -> :sswitch_19
        -0x2b7578e1 -> :sswitch_18
        -0x18d3d54d -> :sswitch_17
        -0x117e564a -> :sswitch_16
        -0x3330ef8 -> :sswitch_15
        -0x2a83503 -> :sswitch_14
        0x78 -> :sswitch_13
        0x79 -> :sswitch_12
        0xe46 -> :sswitch_11
        0xe47 -> :sswitch_10
        0x2ff583 -> :sswitch_f
        0x3306ec -> :sswitch_e
        0x337a8b -> :sswitch_d
        0x4b3162e -> :sswitch_c
        0x5a72f63 -> :sswitch_b
        0x63a48b4 -> :sswitch_a
        0x6be2dc6 -> :sswitch_9
        0xcf0d448 -> :sswitch_8
        0x17f096af -> :sswitch_7
        0x36b25395 -> :sswitch_6
        0x36b3866c -> :sswitch_5
        0x3d3f8e06 -> :sswitch_4
        0x63a518c2 -> :sswitch_3
        0x6ab59576 -> :sswitch_2
        0x6e2146f6 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final L0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 5

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "borderStartColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v3, 0x2f

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "nextFocusRight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v3, 0x2e

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "meetOrSlice"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v3, 0x2d

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "nativeBackgroundAndroid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v3, 0x2c

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "borderEndEndRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v3, 0x2b

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "needsOffscreenAlphaCompositing"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v3, 0x2a

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "focusable"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v3, 0x29

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "borderRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v3, 0x28

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "borderEndColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v3, 0x27

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "hitSlop"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v3, 0x26

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "borderEndStartRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v3, 0x25

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "borderBlockEndColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v3, 0x24

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "borderStyle"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v3, 0x23

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "borderColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v3, 0x22

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "borderBlockColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v3, 0x21

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "nextFocusUp"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v3, 0x20

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "borderBottomRightRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v3, 0x1f

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "borderBottomLeftRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v3, 0x1e

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "nextFocusForward"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v3, 0x1d

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "borderTopRightRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v3, 0x1c

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "borderBlockStartColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v3, 0x1b

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "vbWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v3, 0x1a

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v3, 0x19

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "align"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v3, 0x18

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "minY"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v3, 0x17

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "minX"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v3, 0x16

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "borderStartStartRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v3, 0x15

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "nativeForegroundAndroid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v3, 0x14

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "borderBottomEndRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v3, 0x13

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "borderStartEndRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/16 v3, 0x12

    goto/16 :goto_0

    :sswitch_1e
    const-string v1, "borderLeftColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto/16 :goto_0

    :cond_1e
    const/16 v3, 0x11

    goto/16 :goto_0

    :sswitch_1f
    const-string v1, "removeClippedSubviews"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/16 v3, 0x10

    goto/16 :goto_0

    :sswitch_20
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto/16 :goto_0

    :cond_20
    const/16 v3, 0xf

    goto/16 :goto_0

    :sswitch_21
    const-string v1, "bbWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto/16 :goto_0

    :cond_21
    const/16 v3, 0xe

    goto/16 :goto_0

    :sswitch_22
    const-string v1, "borderTopEndRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto/16 :goto_0

    :cond_22
    const/16 v3, 0xd

    goto/16 :goto_0

    :sswitch_23
    const-string v1, "nextFocusLeft"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto/16 :goto_0

    :cond_23
    const/16 v3, 0xc

    goto/16 :goto_0

    :sswitch_24
    const-string v1, "nextFocusDown"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto/16 :goto_0

    :cond_24
    const/16 v3, 0xb

    goto/16 :goto_0

    :sswitch_25
    const-string v1, "hasTVPreferredFocus"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto/16 :goto_0

    :cond_25
    const/16 v3, 0xa

    goto/16 :goto_0

    :sswitch_26
    const-string v1, "borderBottomStartRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    goto/16 :goto_0

    :cond_26
    const/16 v3, 0x9

    goto/16 :goto_0

    :sswitch_27
    const-string v1, "borderTopStartRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    goto/16 :goto_0

    :cond_27
    const/16 v3, 0x8

    goto/16 :goto_0

    :sswitch_28
    const-string v1, "accessible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_0

    :cond_28
    const/4 v3, 0x7

    goto :goto_0

    :sswitch_29
    const-string v1, "borderTopLeftRadius"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_29

    goto :goto_0

    :cond_29
    const/4 v3, 0x6

    goto :goto_0

    :sswitch_2a
    const-string v1, "borderBottomColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2a

    goto :goto_0

    :cond_2a
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_2b
    const-string v1, "borderTopColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2b

    goto :goto_0

    :cond_2b
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_2c
    const-string v1, "vbHeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    goto :goto_0

    :cond_2c
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_2d
    const-string v1, "backfaceVisibility"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2d

    goto :goto_0

    :cond_2d
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_2e
    const-string v1, "borderRightColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2e

    goto :goto_0

    :cond_2e
    const/4 v3, 0x1

    goto :goto_0

    :sswitch_2f
    const-string v1, "bbHeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2f

    goto :goto_0

    :cond_2f
    move v3, v2

    :goto_0
    const/4 v1, 0x0

    const/4 v4, 0x0

    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderStartColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_1
    check-cast v0, LGx1;

    if-nez p3, :cond_30

    goto :goto_1

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_1
    invoke-interface {v0, p1, v2}, LGx1;->setNextFocusRight(Landroid/view/View;I)V

    return-void

    :pswitch_2
    check-cast v0, LGx1;

    if-nez p3, :cond_31

    goto :goto_2

    :cond_31
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_2
    invoke-interface {v0, p1, v2}, LGx1;->setMeetOrSlice(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LGx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0, p1, p3}, LGx1;->setNativeBackgroundAndroid(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_4
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderEndEndRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_5
    check-cast v0, LGx1;

    if-nez p3, :cond_32

    goto :goto_3

    :cond_32
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_3
    invoke-interface {v0, p1, v2}, LGx1;->setNeedsOffscreenAlphaCompositing(Landroid/view/View;Z)V

    return-void

    :pswitch_6
    check-cast v0, LGx1;

    if-nez p3, :cond_33

    goto :goto_4

    :cond_33
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_4
    invoke-interface {v0, p1, v2}, LGx1;->setFocusable(Landroid/view/View;Z)V

    return-void

    :pswitch_7
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_8
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderEndColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_9
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setHitSlop(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderEndStartRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBlockEndColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_c
    check-cast v0, LGx1;

    if-nez p3, :cond_34

    goto :goto_5

    :cond_34
    move-object v4, p3

    check-cast v4, Ljava/lang/String;

    :goto_5
    invoke-interface {v0, p1, v4}, LGx1;->setBorderStyle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_d
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_e
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBlockColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_f
    check-cast v0, LGx1;

    if-nez p3, :cond_35

    goto :goto_6

    :cond_35
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_6
    invoke-interface {v0, p1, v2}, LGx1;->setNextFocusUp(Landroid/view/View;I)V

    return-void

    :pswitch_10
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBottomRightRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_11
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBottomLeftRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_12
    check-cast v0, LGx1;

    if-nez p3, :cond_36

    goto :goto_7

    :cond_36
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_7
    invoke-interface {v0, p1, v2}, LGx1;->setNextFocusForward(Landroid/view/View;I)V

    return-void

    :pswitch_13
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderTopRightRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_14
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBlockStartColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_15
    check-cast v0, LGx1;

    if-nez p3, :cond_37

    goto :goto_8

    :cond_37
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_8
    invoke-interface {v0, p1, v1}, LGx1;->setVbWidth(Landroid/view/View;F)V

    return-void

    :pswitch_16
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_17
    check-cast v0, LGx1;

    if-nez p3, :cond_38

    goto :goto_9

    :cond_38
    move-object v4, p3

    check-cast v4, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v4}, LGx1;->setAlign(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_18
    check-cast v0, LGx1;

    if-nez p3, :cond_39

    goto :goto_a

    :cond_39
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_a
    invoke-interface {v0, p1, v1}, LGx1;->setMinY(Landroid/view/View;F)V

    return-void

    :pswitch_19
    check-cast v0, LGx1;

    if-nez p3, :cond_3a

    goto :goto_b

    :cond_3a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_b
    invoke-interface {v0, p1, v1}, LGx1;->setMinX(Landroid/view/View;F)V

    return-void

    :pswitch_1a
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderStartStartRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1b
    check-cast v0, LGx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0, p1, p3}, LGx1;->setNativeForegroundAndroid(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_1c
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBottomEndRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1d
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderStartEndRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1e
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderLeftColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_1f
    check-cast v0, LGx1;

    if-nez p3, :cond_3b

    goto :goto_c

    :cond_3b
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_c
    invoke-interface {v0, p1, v2}, LGx1;->setRemoveClippedSubviews(Landroid/view/View;Z)V

    return-void

    :pswitch_20
    check-cast v0, LGx1;

    if-nez p3, :cond_3c

    goto :goto_d

    :cond_3c
    move-object v4, p3

    check-cast v4, Ljava/lang/String;

    :goto_d
    invoke-interface {v0, p1, v4}, LGx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_21
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBbWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_22
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderTopEndRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_23
    check-cast v0, LGx1;

    if-nez p3, :cond_3d

    goto :goto_e

    :cond_3d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_e
    invoke-interface {v0, p1, v2}, LGx1;->setNextFocusLeft(Landroid/view/View;I)V

    return-void

    :pswitch_24
    check-cast v0, LGx1;

    if-nez p3, :cond_3e

    goto :goto_f

    :cond_3e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_f
    invoke-interface {v0, p1, v2}, LGx1;->setNextFocusDown(Landroid/view/View;I)V

    return-void

    :pswitch_25
    check-cast v0, LGx1;

    if-nez p3, :cond_3f

    goto :goto_10

    :cond_3f
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_10
    invoke-interface {v0, p1, v2}, LGx1;->setHasTVPreferredFocus(Landroid/view/View;Z)V

    return-void

    :pswitch_26
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBottomStartRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_27
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderTopStartRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_28
    check-cast v0, LGx1;

    if-nez p3, :cond_40

    goto :goto_11

    :cond_40
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_11
    invoke-interface {v0, p1, v2}, LGx1;->setAccessible(Landroid/view/View;Z)V

    return-void

    :pswitch_29
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBorderTopLeftRadius(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_2a
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderBottomColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_2b
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderTopColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_2c
    check-cast v0, LGx1;

    if-nez p3, :cond_41

    goto :goto_12

    :cond_41
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_12
    invoke-interface {v0, p1, v1}, LGx1;->setVbHeight(Landroid/view/View;F)V

    return-void

    :pswitch_2d
    check-cast v0, LGx1;

    if-nez p3, :cond_42

    goto :goto_13

    :cond_42
    move-object v4, p3

    check-cast v4, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v4}, LGx1;->setBackfaceVisibility(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2e
    check-cast v0, LGx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGx1;->setBorderRightColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_2f
    check-cast v0, LGx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LGx1;->setBbHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7b0ca679 -> :sswitch_2f
        -0x7696880d -> :sswitch_2e
        -0x6532960a -> :sswitch_2d
        -0x5d75250d -> :sswitch_2c
        -0x57ab08a6 -> :sswitch_2b
        -0x4e0397d4 -> :sswitch_2a
        -0x4932ce1e -> :sswitch_29
        -0x4408644a -> :sswitch_28
        -0x42e281b5 -> :sswitch_27
        -0x33b27663 -> :sswitch_26
        -0x2881956d -> :sswitch_25
        -0x25a40819 -> :sswitch_24
        -0x25a08cb4 -> :sswitch_23
        -0x1cd17a3c -> :sswitch_22
        -0x13a7269a -> :sswitch_21
        -0x117e564a -> :sswitch_20
        -0xf06d417 -> :sswitch_1f
        -0xe70d730 -> :sswitch_1e
        -0xd4cc1a9 -> :sswitch_1d
        -0x8d2c26a -> :sswitch_1c
        -0x689bbab -> :sswitch_1b
        -0x1a9a1e2 -> :sswitch_1a
        0x332446 -> :sswitch_19
        0x332447 -> :sswitch_18
        0x5899705 -> :sswitch_17
        0x5a72f63 -> :sswitch_16
        0xe557a7a -> :sswitch_15
        0x124be2c2 -> :sswitch_14
        0x13dfc885 -> :sswitch_13
        0x1e013d60 -> :sswitch_12
        0x22a57450 -> :sswitch_11
        0x230fd3d7 -> :sswitch_10
        0x2762ef20 -> :sswitch_f
        0x28ce5422 -> :sswitch_e
        0x2b158697 -> :sswitch_d
        0x2bf974e5 -> :sswitch_c
        0x2d7a3629 -> :sswitch_b
        0x3647e705 -> :sswitch_a
        0x373ef02d -> :sswitch_9
        0x48c2f394 -> :sswitch_8
        0x506afbde -> :sswitch_7
        0x6118be32 -> :sswitch_6
        0x636835e4 -> :sswitch_5
        0x676fd4fe -> :sswitch_4
        0x682c2a0a -> :sswitch_3
        0x71baeb28 -> :sswitch_2
        0x71e55777 -> :sswitch_1
        0x7e5af16d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final M0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "meetOrSlice"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "vbWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "align"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "minY"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "minX"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_0

    :cond_1c
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_1d
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_1e
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_0

    :cond_1e
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_1f
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_0

    :cond_1f
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_20
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_0

    :cond_20
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_21
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto :goto_0

    :cond_21
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_22
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto :goto_0

    :cond_22
    move v4, v2

    goto :goto_0

    :sswitch_23
    const-string v1, "vbHeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto :goto_0

    :cond_23
    move v4, v3

    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LHx1;

    if-nez p3, :cond_24

    goto :goto_1

    :cond_24
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LHx1;->setMeetOrSlice(Landroid/view/View;I)V

    return-void

    :pswitch_2
    check-cast v0, LHx1;

    if-nez p3, :cond_25

    goto :goto_2

    :cond_25
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LHx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, LHx1;

    if-nez p3, :cond_26

    goto :goto_3

    :cond_26
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_3
    invoke-interface {v0, p1, v3}, LHx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_4
    check-cast v0, LHx1;

    if-nez p3, :cond_27

    goto :goto_4

    :cond_27
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v6}, LHx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v0, LHx1;

    if-nez p3, :cond_28

    goto :goto_5

    :cond_28
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LHx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LHx1;

    if-nez p3, :cond_29

    goto :goto_6

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, LHx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_7
    check-cast v0, LHx1;

    if-nez p3, :cond_2a

    goto :goto_7

    :cond_2a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LHx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_9
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LHx1;

    if-nez p3, :cond_2b

    goto :goto_8

    :cond_2b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_8
    invoke-interface {v0, p1, v5}, LHx1;->setVbWidth(Landroid/view/View;F)V

    return-void

    :pswitch_b
    check-cast v0, LHx1;

    if-nez p3, :cond_2c

    goto :goto_9

    :cond_2c
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v6}, LHx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_c
    check-cast v0, LHx1;

    if-nez p3, :cond_2d

    goto :goto_a

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_a
    invoke-interface {v0, p1, v3}, LHx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_d
    check-cast v0, LHx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LHx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_e
    check-cast v0, LHx1;

    if-nez p3, :cond_2e

    goto :goto_b

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LHx1;->setAlign(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_f
    check-cast v0, LHx1;

    if-nez p3, :cond_2f

    goto :goto_c

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_c
    invoke-interface {v0, p1, v5}, LHx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_10
    check-cast v0, LHx1;

    if-nez p3, :cond_30

    goto :goto_d

    :cond_30
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_d
    invoke-interface {v0, p1, v6}, LHx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_11
    check-cast v0, LHx1;

    if-nez p3, :cond_31

    goto :goto_e

    :cond_31
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_e
    invoke-interface {v0, p1, v5}, LHx1;->setMinY(Landroid/view/View;F)V

    return-void

    :pswitch_12
    check-cast v0, LHx1;

    if-nez p3, :cond_32

    goto :goto_f

    :cond_32
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, LHx1;->setMinX(Landroid/view/View;F)V

    return-void

    :pswitch_13
    check-cast v0, LHx1;

    if-nez p3, :cond_33

    goto :goto_10

    :cond_33
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_10
    invoke-interface {v0, p1, v6}, LHx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_14
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_15
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_16
    check-cast v0, LHx1;

    if-nez p3, :cond_34

    goto :goto_11

    :cond_34
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_11
    invoke-interface {v0, p1, v5}, LHx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_17
    check-cast v0, LHx1;

    if-nez p3, :cond_35

    goto :goto_12

    :cond_35
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_12
    invoke-interface {v0, p1, v1}, LHx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_18
    check-cast v0, LHx1;

    if-nez p3, :cond_36

    goto :goto_13

    :cond_36
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v6}, LHx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_19
    check-cast v0, LHx1;

    if-nez p3, :cond_37

    goto :goto_14

    :cond_37
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_14
    invoke-interface {v0, p1, v1}, LHx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1a
    check-cast v0, LHx1;

    if-nez p3, :cond_38

    goto :goto_15

    :cond_38
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_15
    invoke-interface {v0, p1, v2}, LHx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_1b
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1c
    check-cast v0, LHx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LHx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1d
    check-cast v0, LHx1;

    if-nez p3, :cond_39

    goto :goto_16

    :cond_39
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_16
    invoke-interface {v0, p1, v6}, LHx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1e
    check-cast v0, LHx1;

    if-nez p3, :cond_3a

    goto :goto_17

    :cond_3a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_17
    invoke-interface {v0, p1, v6}, LHx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1f
    check-cast v0, LHx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LHx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_20
    check-cast v0, LHx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LHx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_21
    if-nez p3, :cond_3b

    goto :goto_18

    :cond_3b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_18
    invoke-virtual {v0, p1, v1}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_22
    check-cast v0, LHx1;

    if-nez p3, :cond_3c

    goto :goto_19

    :cond_3c
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_19
    invoke-interface {v0, p1, v6}, LHx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_23
    check-cast v0, LHx1;

    if-nez p3, :cond_3d

    goto :goto_1a

    :cond_3d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_1a
    invoke-interface {v0, p1, v5}, LHx1;->setVbHeight(Landroid/view/View;F)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x5d75250d -> :sswitch_23
        -0x4bf73488 -> :sswitch_22
        -0x4b8807f5 -> :sswitch_21
        -0x4072683f -> :sswitch_20
        -0x3b3da15f -> :sswitch_1f
        -0x37a9a5bf -> :sswitch_1e
        -0x37a98852 -> :sswitch_1d
        -0x352a89c8 -> :sswitch_1c
        -0x2bc67c59 -> :sswitch_1b
        -0x2b7578e1 -> :sswitch_1a
        -0x18d3d54d -> :sswitch_19
        -0x117e564a -> :sswitch_18
        -0x3330ef8 -> :sswitch_17
        -0x2a83503 -> :sswitch_16
        0x2ff583 -> :sswitch_15
        0x300c4f -> :sswitch_14
        0x3306ec -> :sswitch_13
        0x332446 -> :sswitch_12
        0x332447 -> :sswitch_11
        0x337a8b -> :sswitch_10
        0x4b3162e -> :sswitch_f
        0x5899705 -> :sswitch_e
        0x5a72f63 -> :sswitch_d
        0x63a48b4 -> :sswitch_c
        0xcf0d448 -> :sswitch_b
        0xe557a7a -> :sswitch_a
        0x15caa0f0 -> :sswitch_9
        0x17f096af -> :sswitch_8
        0x36b25395 -> :sswitch_7
        0x36b3866c -> :sswitch_6
        0x3d3f8e06 -> :sswitch_5
        0x63a518c2 -> :sswitch_4
        0x6ab59576 -> :sswitch_3
        0x6e2146f6 -> :sswitch_2
        0x71baeb28 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final N0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x29

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x28

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x27

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x26

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "textLength"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x25

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x24

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "content"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "inlineSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "baselineShift"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "dy"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "dx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_17
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_1e
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto/16 :goto_0

    :cond_1e
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_1f
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_20
    const-string v1, "rotate"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto/16 :goto_0

    :cond_20
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_21
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto/16 :goto_0

    :cond_21
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_22
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto :goto_0

    :cond_22
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_23
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto :goto_0

    :cond_23
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_24
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto :goto_0

    :cond_24
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_25
    const-string v1, "verticalAlign"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto :goto_0

    :cond_25
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_26
    const-string v1, "alignmentBaseline"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    goto :goto_0

    :cond_26
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_27
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    goto :goto_0

    :cond_27
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_28
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_0

    :cond_28
    move v4, v2

    goto :goto_0

    :sswitch_29
    const-string v1, "lengthAdjust"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_29

    goto :goto_0

    :cond_29
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LIx1;

    if-nez p3, :cond_2a

    goto :goto_1

    :cond_2a
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LIx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LIx1;

    if-nez p3, :cond_2b

    goto :goto_2

    :cond_2b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LIx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LIx1;

    if-nez p3, :cond_2c

    goto :goto_3

    :cond_2c
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, LIx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setTextLength(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_5
    check-cast v0, LIx1;

    if-nez p3, :cond_2d

    goto :goto_4

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, LIx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LIx1;

    if-nez p3, :cond_2e

    goto :goto_5

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_5
    invoke-interface {v0, p1, v6}, LIx1;->setContent(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, LIx1;

    if-nez p3, :cond_2f

    goto :goto_6

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, LIx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_8
    check-cast v0, LIx1;

    if-nez p3, :cond_30

    goto :goto_7

    :cond_30
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LIx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setInlineSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_c
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setBaselineShift(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_d
    check-cast v0, LIx1;

    if-nez p3, :cond_31

    goto :goto_8

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_8
    invoke-interface {v0, p1, v6}, LIx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, LIx1;

    if-nez p3, :cond_32

    goto :goto_9

    :cond_32
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_9
    invoke-interface {v0, p1, v3}, LIx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_f
    check-cast v0, LIx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LIx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_10
    check-cast v0, LIx1;

    if-nez p3, :cond_33

    goto :goto_a

    :cond_33
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_a
    invoke-interface {v0, p1, v1}, LIx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_11
    check-cast v0, LIx1;

    if-nez p3, :cond_34

    goto :goto_b

    :cond_34
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LIx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, LIx1;

    if-nez p3, :cond_35

    goto :goto_c

    :cond_35
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v6}, LIx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_13
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_14
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_15
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setDy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_16
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setDx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_17
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_18
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_19
    check-cast v0, LIx1;

    if-nez p3, :cond_36

    goto :goto_d

    :cond_36
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_d
    invoke-interface {v0, p1, v1}, LIx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_1a
    check-cast v0, LIx1;

    if-nez p3, :cond_37

    goto :goto_e

    :cond_37
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_e
    invoke-interface {v0, p1, v5}, LIx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1b
    check-cast v0, LIx1;

    if-nez p3, :cond_38

    goto :goto_f

    :cond_38
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_f
    invoke-interface {v0, p1, v6}, LIx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1c
    check-cast v0, LIx1;

    if-nez p3, :cond_39

    goto :goto_10

    :cond_39
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_10
    invoke-interface {v0, p1, v5}, LIx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1d
    check-cast v0, LIx1;

    if-nez p3, :cond_3a

    goto :goto_11

    :cond_3a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_11
    invoke-interface {v0, p1, v2}, LIx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_1e
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1f
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_20
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setRotate(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_21
    check-cast v0, LIx1;

    if-nez p3, :cond_3b

    goto :goto_12

    :cond_3b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, LIx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_22
    check-cast v0, LIx1;

    if-nez p3, :cond_3c

    goto :goto_13

    :cond_3c
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v6}, LIx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_23
    check-cast v0, LIx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LIx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_24
    check-cast v0, LIx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LIx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_25
    check-cast v0, LIx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LIx1;->setVerticalAlign(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_26
    check-cast v0, LIx1;

    if-nez p3, :cond_3d

    goto :goto_14

    :cond_3d
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, LIx1;->setAlignmentBaseline(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_27
    if-nez p3, :cond_3e

    goto :goto_15

    :cond_3e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_15
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_28
    check-cast v0, LIx1;

    if-nez p3, :cond_3f

    goto :goto_16

    :cond_3f
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_16
    invoke-interface {v0, p1, v6}, LIx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_29
    check-cast v0, LIx1;

    if-nez p3, :cond_40

    goto :goto_17

    :cond_40
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_17
    invoke-interface {v0, p1, v6}, LIx1;->setLengthAdjust(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5f8de5eb -> :sswitch_29
        -0x4bf73488 -> :sswitch_28
        -0x4b8807f5 -> :sswitch_27
        -0x45d9a6b8 -> :sswitch_26
        -0x43f186d1 -> :sswitch_25
        -0x4072683f -> :sswitch_24
        -0x3b3da15f -> :sswitch_23
        -0x37a9a5bf -> :sswitch_22
        -0x37a98852 -> :sswitch_21
        -0x372522a5 -> :sswitch_20
        -0x352a89c8 -> :sswitch_1f
        -0x2bc67c59 -> :sswitch_1e
        -0x2b7578e1 -> :sswitch_1d
        -0x18d3d54d -> :sswitch_1c
        -0x117e564a -> :sswitch_1b
        -0x3330ef8 -> :sswitch_1a
        -0x2a83503 -> :sswitch_19
        0x78 -> :sswitch_18
        0x79 -> :sswitch_17
        0xc94 -> :sswitch_16
        0xc95 -> :sswitch_15
        0x2ff583 -> :sswitch_14
        0x300c4f -> :sswitch_13
        0x3306ec -> :sswitch_12
        0x337a8b -> :sswitch_11
        0x4b3162e -> :sswitch_10
        0x5a72f63 -> :sswitch_f
        0x63a48b4 -> :sswitch_e
        0xcf0d448 -> :sswitch_d
        0x1071b93d -> :sswitch_c
        0x15caa0f0 -> :sswitch_b
        0x17f096af -> :sswitch_a
        0x2e60023a -> :sswitch_9
        0x36b25395 -> :sswitch_8
        0x36b3866c -> :sswitch_7
        0x38b73479 -> :sswitch_6
        0x3d3f8e06 -> :sswitch_5
        0x619a1673 -> :sswitch_4
        0x63a518c2 -> :sswitch_3
        0x6ab59576 -> :sswitch_2
        0x6e2146f6 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final O0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x28

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x27

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x26

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x25

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "textLength"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x24

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "inlineSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "baselineShift"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "dy"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "dx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_16
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_19
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_1e
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto/16 :goto_0

    :cond_1e
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_1f
    const-string v1, "rotate"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_20
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto/16 :goto_0

    :cond_20
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_21
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto :goto_0

    :cond_21
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_22
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto :goto_0

    :cond_22
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_23
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto :goto_0

    :cond_23
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_24
    const-string v1, "verticalAlign"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto :goto_0

    :cond_24
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_25
    const-string v1, "alignmentBaseline"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto :goto_0

    :cond_25
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_26
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    goto :goto_0

    :cond_26
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_27
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    goto :goto_0

    :cond_27
    move v4, v2

    goto :goto_0

    :sswitch_28
    const-string v1, "lengthAdjust"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_0

    :cond_28
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LJx1;

    if-nez p3, :cond_29

    goto :goto_1

    :cond_29
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LJx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LJx1;

    if-nez p3, :cond_2a

    goto :goto_2

    :cond_2a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LJx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LJx1;

    if-nez p3, :cond_2b

    goto :goto_3

    :cond_2b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, LJx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setTextLength(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_5
    check-cast v0, LJx1;

    if-nez p3, :cond_2c

    goto :goto_4

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, LJx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LJx1;

    if-nez p3, :cond_2d

    goto :goto_5

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LJx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_7
    check-cast v0, LJx1;

    if-nez p3, :cond_2e

    goto :goto_6

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v6}, LJx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setInlineSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_9
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setBaselineShift(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_c
    check-cast v0, LJx1;

    if-nez p3, :cond_2f

    goto :goto_7

    :cond_2f
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LJx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_d
    check-cast v0, LJx1;

    if-nez p3, :cond_30

    goto :goto_8

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, LJx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_e
    check-cast v0, LJx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LJx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_f
    check-cast v0, LJx1;

    if-nez p3, :cond_31

    goto :goto_9

    :cond_31
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_9
    invoke-interface {v0, p1, v1}, LJx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_10
    check-cast v0, LJx1;

    if-nez p3, :cond_32

    goto :goto_a

    :cond_32
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, LJx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_11
    check-cast v0, LJx1;

    if-nez p3, :cond_33

    goto :goto_b

    :cond_33
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LJx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_13
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_14
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setDy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_15
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setDx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_16
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_17
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_18
    check-cast v0, LJx1;

    if-nez p3, :cond_34

    goto :goto_c

    :cond_34
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_c
    invoke-interface {v0, p1, v1}, LJx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_19
    check-cast v0, LJx1;

    if-nez p3, :cond_35

    goto :goto_d

    :cond_35
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_d
    invoke-interface {v0, p1, v5}, LJx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1a
    check-cast v0, LJx1;

    if-nez p3, :cond_36

    goto :goto_e

    :cond_36
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_e
    invoke-interface {v0, p1, v6}, LJx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1b
    check-cast v0, LJx1;

    if-nez p3, :cond_37

    goto :goto_f

    :cond_37
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, LJx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1c
    check-cast v0, LJx1;

    if-nez p3, :cond_38

    goto :goto_10

    :cond_38
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_10
    invoke-interface {v0, p1, v2}, LJx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_1d
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1e
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1f
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setRotate(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_20
    check-cast v0, LJx1;

    if-nez p3, :cond_39

    goto :goto_11

    :cond_39
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, LJx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_21
    check-cast v0, LJx1;

    if-nez p3, :cond_3a

    goto :goto_12

    :cond_3a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, LJx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_22
    check-cast v0, LJx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LJx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_23
    check-cast v0, LJx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LJx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_24
    check-cast v0, LJx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LJx1;->setVerticalAlign(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_25
    check-cast v0, LJx1;

    if-nez p3, :cond_3b

    goto :goto_13

    :cond_3b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v6}, LJx1;->setAlignmentBaseline(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_26
    if-nez p3, :cond_3c

    goto :goto_14

    :cond_3c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_14
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_27
    check-cast v0, LJx1;

    if-nez p3, :cond_3d

    goto :goto_15

    :cond_3d
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_15
    invoke-interface {v0, p1, v6}, LJx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_28
    check-cast v0, LJx1;

    if-nez p3, :cond_3e

    goto :goto_16

    :cond_3e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_16
    invoke-interface {v0, p1, v6}, LJx1;->setLengthAdjust(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5f8de5eb -> :sswitch_28
        -0x4bf73488 -> :sswitch_27
        -0x4b8807f5 -> :sswitch_26
        -0x45d9a6b8 -> :sswitch_25
        -0x43f186d1 -> :sswitch_24
        -0x4072683f -> :sswitch_23
        -0x3b3da15f -> :sswitch_22
        -0x37a9a5bf -> :sswitch_21
        -0x37a98852 -> :sswitch_20
        -0x372522a5 -> :sswitch_1f
        -0x352a89c8 -> :sswitch_1e
        -0x2bc67c59 -> :sswitch_1d
        -0x2b7578e1 -> :sswitch_1c
        -0x18d3d54d -> :sswitch_1b
        -0x117e564a -> :sswitch_1a
        -0x3330ef8 -> :sswitch_19
        -0x2a83503 -> :sswitch_18
        0x78 -> :sswitch_17
        0x79 -> :sswitch_16
        0xc94 -> :sswitch_15
        0xc95 -> :sswitch_14
        0x2ff583 -> :sswitch_13
        0x300c4f -> :sswitch_12
        0x3306ec -> :sswitch_11
        0x337a8b -> :sswitch_10
        0x4b3162e -> :sswitch_f
        0x5a72f63 -> :sswitch_e
        0x63a48b4 -> :sswitch_d
        0xcf0d448 -> :sswitch_c
        0x1071b93d -> :sswitch_b
        0x15caa0f0 -> :sswitch_a
        0x17f096af -> :sswitch_9
        0x2e60023a -> :sswitch_8
        0x36b25395 -> :sswitch_7
        0x36b3866c -> :sswitch_6
        0x3d3f8e06 -> :sswitch_5
        0x619a1673 -> :sswitch_4
        0x63a518c2 -> :sswitch_3
        0x6ab59576 -> :sswitch_2
        0x6e2146f6 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final P0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x2e

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x2d

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x2c

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x2b

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "textLength"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x2a

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "midLine"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x29

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x28

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x27

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x26

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "inlineSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x25

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x24

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x23

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "baselineShift"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x22

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x21

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x20

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "side"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "href"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "dy"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "dx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto/16 :goto_0

    :cond_18
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_19
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto/16 :goto_0

    :cond_19
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_1a
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto/16 :goto_0

    :cond_1a
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_1b
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto/16 :goto_0

    :cond_1b
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_1c
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto/16 :goto_0

    :cond_1c
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_1d
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto/16 :goto_0

    :cond_1d
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_1e
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto/16 :goto_0

    :cond_1e
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_1f
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto/16 :goto_0

    :cond_1f
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_20
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    goto/16 :goto_0

    :cond_20
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_21
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_21

    goto/16 :goto_0

    :cond_21
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_22
    const-string v1, "rotate"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    goto/16 :goto_0

    :cond_22
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_23
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    goto/16 :goto_0

    :cond_23
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_24
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    goto/16 :goto_0

    :cond_24
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_25
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    goto/16 :goto_0

    :cond_25
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_26
    const-string v1, "method"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_26

    goto/16 :goto_0

    :cond_26
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_27
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    goto :goto_0

    :cond_27
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_28
    const-string v1, "verticalAlign"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_0

    :cond_28
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_29
    const-string v1, "alignmentBaseline"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_29

    goto :goto_0

    :cond_29
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_2a
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2a

    goto :goto_0

    :cond_2a
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_2b
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2b

    goto :goto_0

    :cond_2b
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_2c
    const-string v1, "lengthAdjust"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    goto :goto_0

    :cond_2c
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_2d
    const-string v1, "startOffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2d

    goto :goto_0

    :cond_2d
    move v4, v2

    goto :goto_0

    :sswitch_2e
    const-string v1, "spacing"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2e

    goto :goto_0

    :cond_2e
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LKx1;

    if-nez p3, :cond_2f

    goto :goto_1

    :cond_2f
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LKx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LKx1;

    if-nez p3, :cond_30

    goto :goto_2

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LKx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LKx1;

    if-nez p3, :cond_31

    goto :goto_3

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, LKx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setTextLength(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_5
    check-cast v0, LKx1;

    if-nez p3, :cond_32

    goto :goto_4

    :cond_32
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v6}, LKx1;->setMidLine(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_6
    check-cast v0, LKx1;

    if-nez p3, :cond_33

    goto :goto_5

    :cond_33
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LKx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_7
    check-cast v0, LKx1;

    if-nez p3, :cond_34

    goto :goto_6

    :cond_34
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, LKx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_8
    check-cast v0, LKx1;

    if-nez p3, :cond_35

    goto :goto_7

    :cond_35
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LKx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setInlineSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_b
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_c
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setBaselineShift(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_d
    check-cast v0, LKx1;

    if-nez p3, :cond_36

    goto :goto_8

    :cond_36
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_8
    invoke-interface {v0, p1, v6}, LKx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, LKx1;

    if-nez p3, :cond_37

    goto :goto_9

    :cond_37
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_9
    invoke-interface {v0, p1, v3}, LKx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_f
    check-cast v0, LKx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LKx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_10
    check-cast v0, LKx1;

    if-nez p3, :cond_38

    goto :goto_a

    :cond_38
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_a
    invoke-interface {v0, p1, v1}, LKx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_11
    check-cast v0, LKx1;

    if-nez p3, :cond_39

    goto :goto_b

    :cond_39
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LKx1;->setSide(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, LKx1;

    if-nez p3, :cond_3a

    goto :goto_c

    :cond_3a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v6}, LKx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_13
    check-cast v0, LKx1;

    if-nez p3, :cond_3b

    goto :goto_d

    :cond_3b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_d
    invoke-interface {v0, p1, v6}, LKx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_14
    check-cast v0, LKx1;

    if-nez p3, :cond_3c

    goto :goto_e

    :cond_3c
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_e
    invoke-interface {v0, p1, v6}, LKx1;->setHref(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_15
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_16
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_17
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setDy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_18
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setDx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_19
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1a
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1b
    check-cast v0, LKx1;

    if-nez p3, :cond_3d

    goto :goto_f

    :cond_3d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_f
    invoke-interface {v0, p1, v1}, LKx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_1c
    check-cast v0, LKx1;

    if-nez p3, :cond_3e

    goto :goto_10

    :cond_3e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_10
    invoke-interface {v0, p1, v5}, LKx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1d
    check-cast v0, LKx1;

    if-nez p3, :cond_3f

    goto :goto_11

    :cond_3f
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, LKx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1e
    check-cast v0, LKx1;

    if-nez p3, :cond_40

    goto :goto_12

    :cond_40
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_12
    invoke-interface {v0, p1, v5}, LKx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1f
    check-cast v0, LKx1;

    if-nez p3, :cond_41

    goto :goto_13

    :cond_41
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_13
    invoke-interface {v0, p1, v2}, LKx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_20
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_21
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_22
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setRotate(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_23
    check-cast v0, LKx1;

    if-nez p3, :cond_42

    goto :goto_14

    :cond_42
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, LKx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_24
    check-cast v0, LKx1;

    if-nez p3, :cond_43

    goto :goto_15

    :cond_43
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_15
    invoke-interface {v0, p1, v6}, LKx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_25
    check-cast v0, LKx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LKx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_26
    check-cast v0, LKx1;

    if-nez p3, :cond_44

    goto :goto_16

    :cond_44
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_16
    invoke-interface {v0, p1, v6}, LKx1;->setMethod(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_27
    check-cast v0, LKx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LKx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_28
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setVerticalAlign(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_29
    check-cast v0, LKx1;

    if-nez p3, :cond_45

    goto :goto_17

    :cond_45
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_17
    invoke-interface {v0, p1, v6}, LKx1;->setAlignmentBaseline(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2a
    if-nez p3, :cond_46

    goto :goto_18

    :cond_46
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_18
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_2b
    check-cast v0, LKx1;

    if-nez p3, :cond_47

    goto :goto_19

    :cond_47
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_19
    invoke-interface {v0, p1, v6}, LKx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2c
    check-cast v0, LKx1;

    if-nez p3, :cond_48

    goto :goto_1a

    :cond_48
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_1a
    invoke-interface {v0, p1, v6}, LKx1;->setLengthAdjust(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2d
    check-cast v0, LKx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LKx1;->setStartOffset(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_2e
    check-cast v0, LKx1;

    if-nez p3, :cond_49

    goto :goto_1b

    :cond_49
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_1b
    invoke-interface {v0, p1, v6}, LKx1;->setSpacing(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x77ef1bbd -> :sswitch_2e
        -0x76d93c6b -> :sswitch_2d
        -0x5f8de5eb -> :sswitch_2c
        -0x4bf73488 -> :sswitch_2b
        -0x4b8807f5 -> :sswitch_2a
        -0x45d9a6b8 -> :sswitch_29
        -0x43f186d1 -> :sswitch_28
        -0x4072683f -> :sswitch_27
        -0x403a2f1f -> :sswitch_26
        -0x3b3da15f -> :sswitch_25
        -0x37a9a5bf -> :sswitch_24
        -0x37a98852 -> :sswitch_23
        -0x372522a5 -> :sswitch_22
        -0x352a89c8 -> :sswitch_21
        -0x2bc67c59 -> :sswitch_20
        -0x2b7578e1 -> :sswitch_1f
        -0x18d3d54d -> :sswitch_1e
        -0x117e564a -> :sswitch_1d
        -0x3330ef8 -> :sswitch_1c
        -0x2a83503 -> :sswitch_1b
        0x78 -> :sswitch_1a
        0x79 -> :sswitch_19
        0xc94 -> :sswitch_18
        0xc95 -> :sswitch_17
        0x2ff583 -> :sswitch_16
        0x300c4f -> :sswitch_15
        0x30ff2b -> :sswitch_14
        0x3306ec -> :sswitch_13
        0x337a8b -> :sswitch_12
        0x35dd57 -> :sswitch_11
        0x4b3162e -> :sswitch_10
        0x5a72f63 -> :sswitch_f
        0x63a48b4 -> :sswitch_e
        0xcf0d448 -> :sswitch_d
        0x1071b93d -> :sswitch_c
        0x15caa0f0 -> :sswitch_b
        0x17f096af -> :sswitch_a
        0x2e60023a -> :sswitch_9
        0x36b25395 -> :sswitch_8
        0x36b3866c -> :sswitch_7
        0x3d3f8e06 -> :sswitch_6
        0x3ed9665c -> :sswitch_5
        0x619a1673 -> :sswitch_4
        0x63a518c2 -> :sswitch_3
        0x6ab59576 -> :sswitch_2
        0x6e2146f6 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final Q0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "strokeWidth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "width"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "href"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_11
    const-string/jumbo v1, "y"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "x"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_0

    :cond_18
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_19
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_1a
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_1b
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_0

    :cond_1b
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1c
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_0

    :cond_1c
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1d
    const-string v1, "height"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1e
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_0

    :cond_1e
    move v4, v2

    goto :goto_0

    :sswitch_1f
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_0

    :cond_1f
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, LLx1;

    if-nez p3, :cond_20

    goto :goto_1

    :cond_20
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LLx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LLx1;

    if-nez p3, :cond_21

    goto :goto_2

    :cond_21
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LLx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, LLx1;

    if-nez p3, :cond_22

    goto :goto_3

    :cond_22
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, LLx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LLx1;

    if-nez p3, :cond_23

    goto :goto_4

    :cond_23
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, LLx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, LLx1;

    if-nez p3, :cond_24

    goto :goto_5

    :cond_24
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, LLx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, LLx1;

    if-nez p3, :cond_25

    goto :goto_6

    :cond_25
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v6}, LLx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_8
    check-cast v0, LLx1;

    if-nez p3, :cond_26

    goto :goto_7

    :cond_26
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, LLx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, LLx1;

    if-nez p3, :cond_27

    goto :goto_8

    :cond_27
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, LLx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_b
    check-cast v0, LLx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LLx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_c
    check-cast v0, LLx1;

    if-nez p3, :cond_28

    goto :goto_9

    :cond_28
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_9
    invoke-interface {v0, p1, v1}, LLx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_d
    check-cast v0, LLx1;

    if-nez p3, :cond_29

    goto :goto_a

    :cond_29
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, LLx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, LLx1;

    if-nez p3, :cond_2a

    goto :goto_b

    :cond_2a
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, LLx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_f
    check-cast v0, LLx1;

    if-nez p3, :cond_2b

    goto :goto_c

    :cond_2b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v6}, LLx1;->setHref(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_10
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_11
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_12
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_13
    check-cast v0, LLx1;

    if-nez p3, :cond_2c

    goto :goto_d

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_d
    invoke-interface {v0, p1, v1}, LLx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_14
    check-cast v0, LLx1;

    if-nez p3, :cond_2d

    goto :goto_e

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_e
    invoke-interface {v0, p1, v5}, LLx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_15
    check-cast v0, LLx1;

    if-nez p3, :cond_2e

    goto :goto_f

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_f
    invoke-interface {v0, p1, v6}, LLx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_16
    check-cast v0, LLx1;

    if-nez p3, :cond_2f

    goto :goto_10

    :cond_2f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_10
    invoke-interface {v0, p1, v5}, LLx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_17
    check-cast v0, LLx1;

    if-nez p3, :cond_30

    goto :goto_11

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_11
    invoke-interface {v0, p1, v2}, LLx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_18
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_19
    check-cast v0, LLx1;

    if-nez p3, :cond_31

    goto :goto_12

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, LLx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    check-cast v0, LLx1;

    if-nez p3, :cond_32

    goto :goto_13

    :cond_32
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v6}, LLx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1b
    check-cast v0, LLx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LLx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1c
    check-cast v0, LLx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, LLx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1d
    check-cast v0, LLx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, LLx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1e
    if-nez p3, :cond_33

    goto :goto_14

    :cond_33
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_14
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1f
    check-cast v0, LLx1;

    if-nez p3, :cond_34

    goto :goto_15

    :cond_34
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_15
    invoke-interface {v0, p1, v6}, LLx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4bf73488 -> :sswitch_1f
        -0x4b8807f5 -> :sswitch_1e
        -0x48c76ed9 -> :sswitch_1d
        -0x4072683f -> :sswitch_1c
        -0x3b3da15f -> :sswitch_1b
        -0x37a9a5bf -> :sswitch_1a
        -0x37a98852 -> :sswitch_19
        -0x352a89c8 -> :sswitch_18
        -0x2b7578e1 -> :sswitch_17
        -0x18d3d54d -> :sswitch_16
        -0x117e564a -> :sswitch_15
        -0x3330ef8 -> :sswitch_14
        -0x2a83503 -> :sswitch_13
        0x78 -> :sswitch_12
        0x79 -> :sswitch_11
        0x2ff583 -> :sswitch_10
        0x30ff2b -> :sswitch_f
        0x3306ec -> :sswitch_e
        0x337a8b -> :sswitch_d
        0x4b3162e -> :sswitch_c
        0x5a72f63 -> :sswitch_b
        0x63a48b4 -> :sswitch_a
        0x6be2dc6 -> :sswitch_9
        0xcf0d448 -> :sswitch_8
        0x17f096af -> :sswitch_7
        0x36b25395 -> :sswitch_6
        0x36b3866c -> :sswitch_5
        0x3d3f8e06 -> :sswitch_4
        0x63a518c2 -> :sswitch_3
        0x6ab59576 -> :sswitch_2
        0x6e2146f6 -> :sswitch_1
        0x72aeea6e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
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
    .end packed-switch
.end method

.method private final R0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 5

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x5

    const/4 v3, 0x0

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "trackColorOff"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_1
    const-string v1, "disabled"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    move v4, v2

    goto :goto_0

    :sswitch_2
    const-string v1, "value"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_3
    const-string v1, "trackColorOn"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_4
    const-string v1, "blurRounds"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_5
    const-string v1, "thumbColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    const/4 v4, 0x1

    goto :goto_0

    :sswitch_6
    const-string v1, "blurAmount"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_0

    :cond_6
    move v4, v3

    :goto_0
    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LBA1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LBA1;->setTrackColorOff(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_1
    check-cast v0, LBA1;

    if-nez p3, :cond_7

    goto :goto_1

    :cond_7
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, LBA1;->setDisabled(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LBA1;

    if-nez p3, :cond_8

    goto :goto_2

    :cond_8
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, LBA1;->setValue(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, LBA1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LBA1;->setTrackColorOn(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_4
    check-cast v0, LBA1;

    if-nez p3, :cond_9

    goto :goto_3

    :cond_9
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_3
    invoke-interface {v0, p1, v2}, LBA1;->setBlurRounds(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, LBA1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LBA1;->setThumbColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_6
    check-cast v0, LBA1;

    if-nez p3, :cond_a

    const-wide/high16 p2, 0x4024000000000000L    # 10.0

    goto :goto_4

    :cond_a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p2

    :goto_4
    invoke-interface {v0, p1, p2, p3}, LBA1;->setBlurAmount(Landroid/view/View;D)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7174bc61 -> :sswitch_6
        -0x67dbbcd3 -> :sswitch_5
        -0x54538c14 -> :sswitch_4
        -0x486f6729 -> :sswitch_3
        0x6ac9171 -> :sswitch_2
        0x10263a7c -> :sswitch_1
        0x3a828177 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final S0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "ignoreSafeArea"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_1
    const-string v1, "reducedTransparencyFallbackColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_2
    const-string v1, "blurType"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_3
    const-string v1, "blurRounds"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move v3, v2

    goto :goto_0

    :sswitch_4
    const-string v1, "blurAmount"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v3, 0x0

    :goto_0
    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LGA1;

    if-nez p3, :cond_5

    goto :goto_1

    :cond_5
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_1
    invoke-interface {v0, p1, v2}, LGA1;->setIgnoreSafeArea(Landroid/view/View;Z)V

    return-void

    :pswitch_1
    check-cast v0, LGA1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LGA1;->setReducedTransparencyFallbackColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_2
    check-cast v0, LGA1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, LGA1;->setBlurType(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_3
    check-cast v0, LGA1;

    if-nez p3, :cond_6

    const/4 p2, 0x5

    goto :goto_2

    :cond_6
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result p2

    :goto_2
    invoke-interface {v0, p1, p2}, LGA1;->setBlurRounds(Landroid/view/View;I)V

    return-void

    :pswitch_4
    check-cast v0, LGA1;

    if-nez p3, :cond_7

    const-wide/high16 p2, 0x4024000000000000L    # 10.0

    goto :goto_3

    :cond_7
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p2

    :goto_3
    invoke-interface {v0, p1, p2, p3}, LGA1;->setBlurAmount(Landroid/view/View;D)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x7174bc61 -> :sswitch_4
        -0x54538c14 -> :sswitch_3
        -0x1c9657bf -> :sswitch_2
        0xad8e30b -> :sswitch_1
        0x2cdce5ac -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final T0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "glassType"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_1
    const-string v1, "ignoreSafeArea"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_2
    const-string v1, "isInteractive"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_3
    const-string v1, "reducedTransparencyFallbackColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_4
    const-string v1, "glassOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    move v3, v2

    goto :goto_0

    :sswitch_5
    const-string v1, "glassTintColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    const/4 v3, 0x0

    :goto_0
    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LZA1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, LZA1;->setGlassType(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1
    check-cast v0, LZA1;

    if-nez p3, :cond_6

    goto :goto_1

    :cond_6
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_1
    invoke-interface {v0, p1, v2}, LZA1;->setIgnoreSafeArea(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LZA1;

    if-nez p3, :cond_7

    goto :goto_2

    :cond_7
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_2
    invoke-interface {v0, p1, v2}, LZA1;->setIsInteractive(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, LZA1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LZA1;->setReducedTransparencyFallbackColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_4
    check-cast v0, LZA1;

    if-nez p3, :cond_8

    const-wide/high16 p2, 0x3ff0000000000000L    # 1.0

    goto :goto_3

    :cond_8
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p2

    :goto_3
    invoke-interface {v0, p1, p2, p3}, LZA1;->setGlassOpacity(Landroid/view/View;D)V

    return-void

    :pswitch_5
    check-cast v0, LZA1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LZA1;->setGlassTintColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x2fdfaaf4 -> :sswitch_5
        -0x2aa19b11 -> :sswitch_4
        0xad8e30b -> :sswitch_3
        0x19df6b58 -> :sswitch_2
        0x2cdce5ac -> :sswitch_1
        0x507decd6 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    iget v4, v0, Lkx1;->c:I

    const-string v5, "result"

    const/high16 v7, 0x3f800000    # 1.0f

    const/16 v8, 0xb

    const-string v9, "name"

    const/16 v10, 0xa

    const/16 v11, 0x9

    const/16 v12, 0x8

    const-string v13, "width"

    const-string/jumbo v14, "y"

    const-string v15, "x"

    const-string v6, "height"

    const/16 v16, 0x7

    const/16 v17, 0x6

    const/16 v18, 0x0

    const/16 v19, 0x4

    const/16 v20, 0x3

    const/16 v21, 0x2

    const/16 v22, -0x1

    const/16 v23, 0x5

    const/16 v24, 0x1

    const/16 v25, 0x0

    packed-switch v4, :pswitch_data_0

    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_0

    :goto_0
    move/from16 v19, v22

    goto :goto_1

    :sswitch_0
    const-string v5, "reducedTransparencyFallbackColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    move/from16 v19, v23

    goto :goto_1

    :sswitch_1
    const-string v5, "blurType"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_0

    :sswitch_2
    const-string v5, "direction"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    move/from16 v19, v20

    goto :goto_1

    :sswitch_3
    const-string v5, "blurRounds"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    move/from16 v19, v21

    goto :goto_1

    :sswitch_4
    const-string v5, "blurAmount"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_0

    :cond_3
    move/from16 v19, v24

    goto :goto_1

    :sswitch_5
    const-string v5, "startOffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_0

    :cond_4
    move/from16 v19, v25

    :cond_5
    :goto_1
    packed-switch v19, :pswitch_data_1

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_6

    :pswitch_0
    check-cast v4, LfB1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LfB1;->setReducedTransparencyFallbackColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_6

    :pswitch_1
    check-cast v4, LfB1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LfB1;->setBlurType(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_6

    :pswitch_2
    check-cast v4, LfB1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LfB1;->setDirection(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_6

    :pswitch_3
    check-cast v4, LfB1;

    if-nez v3, :cond_6

    :goto_2
    move/from16 v2, v23

    goto :goto_3

    :cond_6
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v23

    goto :goto_2

    :goto_3
    invoke-interface {v4, v1, v2}, LfB1;->setBlurRounds(Landroid/view/View;I)V

    goto :goto_6

    :pswitch_4
    check-cast v4, LfB1;

    if-nez v3, :cond_7

    const-wide/high16 v2, 0x4034000000000000L    # 20.0

    goto :goto_4

    :cond_7
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    :goto_4
    invoke-interface {v4, v1, v2, v3}, LfB1;->setBlurAmount(Landroid/view/View;D)V

    goto :goto_6

    :pswitch_5
    check-cast v4, LfB1;

    if-nez v3, :cond_8

    const-wide/16 v2, 0x0

    goto :goto_5

    :cond_8
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    :goto_5
    invoke-interface {v4, v1, v2, v3}, LfB1;->setStartOffset(Landroid/view/View;D)V

    :goto_6
    return-void

    :pswitch_6
    invoke-direct/range {p0 .. p3}, Lkx1;->T0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_7
    invoke-direct/range {p0 .. p3}, Lkx1;->S0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_8
    invoke-direct/range {p0 .. p3}, Lkx1;->R0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_9
    invoke-direct/range {p0 .. p3}, Lkx1;->Q0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_a
    invoke-direct/range {p0 .. p3}, Lkx1;->P0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_b
    invoke-direct/range {p0 .. p3}, Lkx1;->O0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_c
    invoke-direct/range {p0 .. p3}, Lkx1;->N0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_d
    invoke-direct/range {p0 .. p3}, Lkx1;->M0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_e
    invoke-direct/range {p0 .. p3}, Lkx1;->L0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_f
    invoke-direct/range {p0 .. p3}, Lkx1;->K0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_10
    invoke-direct/range {p0 .. p3}, Lkx1;->J0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_11
    invoke-direct/range {p0 .. p3}, Lkx1;->I0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_12
    invoke-direct/range {p0 .. p3}, Lkx1;->H0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_13
    invoke-direct/range {p0 .. p3}, Lkx1;->G0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_14
    invoke-direct/range {p0 .. p3}, Lkx1;->F0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_15
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_1

    :goto_7
    move/from16 v8, v22

    goto/16 :goto_8

    :sswitch_6
    const-string v5, "responsible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_7

    :cond_9
    const/16 v8, 0x12

    goto/16 :goto_8

    :sswitch_7
    const-string v5, "gradientTransform"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    goto :goto_7

    :cond_a
    const/16 v8, 0x11

    goto/16 :goto_8

    :sswitch_8
    const-string v5, "display"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b

    goto :goto_7

    :cond_b
    const/16 v8, 0x10

    goto/16 :goto_8

    :sswitch_9
    const-string v5, "clipRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    goto :goto_7

    :cond_c
    const/16 v8, 0xf

    goto/16 :goto_8

    :sswitch_a
    const-string v5, "clipPath"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d

    goto :goto_7

    :cond_d
    const/16 v8, 0xe

    goto/16 :goto_8

    :sswitch_b
    const-string v5, "markerStart"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e

    goto :goto_7

    :cond_e
    const/16 v8, 0xd

    goto/16 :goto_8

    :sswitch_c
    const-string v5, "gradient"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_f

    goto :goto_7

    :cond_f
    const/16 v8, 0xc

    goto/16 :goto_8

    :sswitch_d
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    goto :goto_7

    :sswitch_e
    const-string v5, "mask"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10

    goto :goto_7

    :cond_10
    move v8, v10

    goto/16 :goto_8

    :sswitch_f
    const-string/jumbo v5, "y2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    goto :goto_7

    :cond_11
    move v8, v11

    goto/16 :goto_8

    :sswitch_10
    const-string/jumbo v5, "y1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    goto/16 :goto_7

    :cond_12
    move v8, v12

    goto/16 :goto_8

    :sswitch_11
    const-string v5, "x2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13

    goto/16 :goto_7

    :cond_13
    move/from16 v8, v16

    goto :goto_8

    :sswitch_12
    const-string v5, "x1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14

    goto/16 :goto_7

    :cond_14
    move/from16 v8, v17

    goto :goto_8

    :sswitch_13
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    goto/16 :goto_7

    :cond_15
    move/from16 v8, v23

    goto :goto_8

    :sswitch_14
    const-string v5, "markerMid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16

    goto/16 :goto_7

    :cond_16
    move/from16 v8, v19

    goto :goto_8

    :sswitch_15
    const-string v5, "markerEnd"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_17

    goto/16 :goto_7

    :cond_17
    move/from16 v8, v20

    goto :goto_8

    :sswitch_16
    const-string v5, "matrix"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_18

    goto/16 :goto_7

    :cond_18
    move/from16 v8, v21

    goto :goto_8

    :sswitch_17
    const-string v5, "opacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_19

    goto/16 :goto_7

    :cond_19
    move/from16 v8, v24

    goto :goto_8

    :sswitch_18
    const-string v5, "gradientUnits"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1a

    goto/16 :goto_7

    :cond_1a
    move/from16 v8, v25

    :cond_1b
    :goto_8
    packed-switch v8, :pswitch_data_2

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_20

    :pswitch_16
    check-cast v4, Lyx1;

    if-nez v3, :cond_1c

    :goto_9
    move/from16 v2, v25

    goto :goto_a

    :cond_1c
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    goto :goto_9

    :goto_a
    invoke-interface {v4, v1, v2}, Lyx1;->setResponsible(Landroid/view/View;Z)V

    goto/16 :goto_20

    :pswitch_17
    check-cast v4, Lyx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lyx1;->setGradientTransform(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_20

    :pswitch_18
    check-cast v4, Lyx1;

    if-nez v3, :cond_1d

    :goto_b
    move-object/from16 v2, v18

    goto :goto_c

    :cond_1d
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_b

    :goto_c
    invoke-interface {v4, v1, v2}, Lyx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_20

    :pswitch_19
    check-cast v4, Lyx1;

    if-nez v3, :cond_1e

    :goto_d
    move/from16 v2, v25

    goto :goto_e

    :cond_1e
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_d

    :goto_e
    invoke-interface {v4, v1, v2}, Lyx1;->setClipRule(Landroid/view/View;I)V

    goto/16 :goto_20

    :pswitch_1a
    check-cast v4, Lyx1;

    if-nez v3, :cond_1f

    :goto_f
    move-object/from16 v2, v18

    goto :goto_10

    :cond_1f
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_f

    :goto_10
    invoke-interface {v4, v1, v2}, Lyx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_20

    :pswitch_1b
    check-cast v4, Lyx1;

    if-nez v3, :cond_20

    :goto_11
    move-object/from16 v2, v18

    goto :goto_12

    :cond_20
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_11

    :goto_12
    invoke-interface {v4, v1, v2}, Lyx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_20

    :pswitch_1c
    check-cast v4, Lyx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lyx1;->setGradient(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_20

    :pswitch_1d
    check-cast v4, Lyx1;

    if-nez v3, :cond_21

    :goto_13
    move-object/from16 v2, v18

    goto :goto_14

    :cond_21
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_13

    :goto_14
    invoke-interface {v4, v1, v2}, Lyx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_20

    :pswitch_1e
    check-cast v4, Lyx1;

    if-nez v3, :cond_22

    :goto_15
    move-object/from16 v2, v18

    goto :goto_16

    :cond_22
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_15

    :goto_16
    invoke-interface {v4, v1, v2}, Lyx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_20

    :pswitch_1f
    check-cast v4, Lyx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lyx1;->setY2(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_20

    :pswitch_20
    check-cast v4, Lyx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lyx1;->setY1(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_20

    :pswitch_21
    check-cast v4, Lyx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lyx1;->setX2(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_20

    :pswitch_22
    check-cast v4, Lyx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lyx1;->setX1(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_20

    :pswitch_23
    check-cast v4, Lyx1;

    if-nez v3, :cond_23

    :goto_17
    move-object/from16 v2, v18

    goto :goto_18

    :cond_23
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_17

    :goto_18
    invoke-interface {v4, v1, v2}, Lyx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_20

    :pswitch_24
    check-cast v4, Lyx1;

    if-nez v3, :cond_24

    :goto_19
    move-object/from16 v2, v18

    goto :goto_1a

    :cond_24
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_19

    :goto_1a
    invoke-interface {v4, v1, v2}, Lyx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_20

    :pswitch_25
    check-cast v4, Lyx1;

    if-nez v3, :cond_25

    :goto_1b
    move-object/from16 v2, v18

    goto :goto_1c

    :cond_25
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_1b

    :goto_1c
    invoke-interface {v4, v1, v2}, Lyx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_20

    :pswitch_26
    check-cast v4, Lyx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lyx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_20

    :pswitch_27
    if-nez v3, :cond_26

    goto :goto_1d

    :cond_26
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_1d
    invoke-virtual {v4, v1, v7}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    goto :goto_20

    :pswitch_28
    check-cast v4, Lyx1;

    if-nez v3, :cond_27

    :goto_1e
    move/from16 v2, v25

    goto :goto_1f

    :cond_27
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_1e

    :goto_1f
    invoke-interface {v4, v1, v2}, Lyx1;->setGradientUnits(Landroid/view/View;I)V

    :goto_20
    return-void

    :pswitch_29
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_2

    :goto_21
    move/from16 v8, v22

    goto/16 :goto_22

    :sswitch_19
    const-string v5, "strokeWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_28

    goto :goto_21

    :cond_28
    const/16 v8, 0x1e

    goto/16 :goto_22

    :sswitch_1a
    const-string v5, "responsible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_29

    goto :goto_21

    :cond_29
    const/16 v8, 0x1d

    goto/16 :goto_22

    :sswitch_1b
    const-string v5, "strokeLinejoin"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2a

    goto :goto_21

    :cond_2a
    const/16 v8, 0x1c

    goto/16 :goto_22

    :sswitch_1c
    const-string v5, "display"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2b

    goto :goto_21

    :cond_2b
    const/16 v8, 0x1b

    goto/16 :goto_22

    :sswitch_1d
    const-string v5, "strokeLinecap"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2c

    goto :goto_21

    :cond_2c
    const/16 v8, 0x1a

    goto/16 :goto_22

    :sswitch_1e
    const-string v5, "clipRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2d

    goto :goto_21

    :cond_2d
    const/16 v8, 0x19

    goto/16 :goto_22

    :sswitch_1f
    const-string v5, "clipPath"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2e

    goto :goto_21

    :cond_2e
    const/16 v8, 0x18

    goto/16 :goto_22

    :sswitch_20
    const-string v5, "strokeDasharray"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2f

    goto :goto_21

    :cond_2f
    const/16 v8, 0x17

    goto/16 :goto_22

    :sswitch_21
    const-string v5, "markerStart"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_30

    goto :goto_21

    :cond_30
    const/16 v8, 0x16

    goto/16 :goto_22

    :sswitch_22
    const-string v5, "vectorEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_31

    goto/16 :goto_21

    :cond_31
    const/16 v8, 0x15

    goto/16 :goto_22

    :sswitch_23
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_32

    goto/16 :goto_21

    :cond_32
    const/16 v8, 0x14

    goto/16 :goto_22

    :sswitch_24
    const-string v5, "strokeMiterlimit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_33

    goto/16 :goto_21

    :cond_33
    const/16 v8, 0x13

    goto/16 :goto_22

    :sswitch_25
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_34

    goto/16 :goto_21

    :cond_34
    const/16 v8, 0x12

    goto/16 :goto_22

    :sswitch_26
    const-string v5, "mask"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_35

    goto/16 :goto_21

    :cond_35
    const/16 v8, 0x11

    goto/16 :goto_22

    :sswitch_27
    const-string v5, "fill"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_36

    goto/16 :goto_21

    :cond_36
    const/16 v8, 0x10

    goto/16 :goto_22

    :sswitch_28
    const-string/jumbo v5, "y2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_37

    goto/16 :goto_21

    :cond_37
    const/16 v8, 0xf

    goto/16 :goto_22

    :sswitch_29
    const-string/jumbo v5, "y1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_38

    goto/16 :goto_21

    :cond_38
    const/16 v8, 0xe

    goto/16 :goto_22

    :sswitch_2a
    const-string v5, "x2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_39

    goto/16 :goto_21

    :cond_39
    const/16 v8, 0xd

    goto/16 :goto_22

    :sswitch_2b
    const-string v5, "x1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3a

    goto/16 :goto_21

    :cond_3a
    const/16 v8, 0xc

    goto/16 :goto_22

    :sswitch_2c
    const-string v5, "strokeDashoffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_46

    goto/16 :goto_21

    :sswitch_2d
    const-string v5, "fillOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3b

    goto/16 :goto_21

    :cond_3b
    move v8, v10

    goto/16 :goto_22

    :sswitch_2e
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3c

    goto/16 :goto_21

    :cond_3c
    move v8, v11

    goto/16 :goto_22

    :sswitch_2f
    const-string v5, "strokeOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    goto/16 :goto_21

    :cond_3d
    move v8, v12

    goto/16 :goto_22

    :sswitch_30
    const-string v5, "fillRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3e

    goto/16 :goto_21

    :cond_3e
    move/from16 v8, v16

    goto :goto_22

    :sswitch_31
    const-string v5, "stroke"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3f

    goto/16 :goto_21

    :cond_3f
    move/from16 v8, v17

    goto :goto_22

    :sswitch_32
    const-string v5, "markerMid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_40

    goto/16 :goto_21

    :cond_40
    move/from16 v8, v23

    goto :goto_22

    :sswitch_33
    const-string v5, "markerEnd"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_41

    goto/16 :goto_21

    :cond_41
    move/from16 v8, v19

    goto :goto_22

    :sswitch_34
    const-string v5, "propList"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_42

    goto/16 :goto_21

    :cond_42
    move/from16 v8, v20

    goto :goto_22

    :sswitch_35
    const-string v5, "matrix"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_43

    goto/16 :goto_21

    :cond_43
    move/from16 v8, v21

    goto :goto_22

    :sswitch_36
    const-string v5, "opacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_44

    goto/16 :goto_21

    :cond_44
    move/from16 v8, v24

    goto :goto_22

    :sswitch_37
    const-string v5, "filter"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_45

    goto/16 :goto_21

    :cond_45
    move/from16 v8, v25

    :cond_46
    :goto_22
    packed-switch v8, :pswitch_data_3

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_46

    :pswitch_2a
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_2b
    check-cast v4, Lxx1;

    if-nez v3, :cond_47

    :goto_23
    move/from16 v2, v25

    goto :goto_24

    :cond_47
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    goto :goto_23

    :goto_24
    invoke-interface {v4, v1, v2}, Lxx1;->setResponsible(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_2c
    check-cast v4, Lxx1;

    if-nez v3, :cond_48

    :goto_25
    move/from16 v2, v25

    goto :goto_26

    :cond_48
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_25

    :goto_26
    invoke-interface {v4, v1, v2}, Lxx1;->setStrokeLinejoin(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_2d
    check-cast v4, Lxx1;

    if-nez v3, :cond_49

    :goto_27
    move-object/from16 v2, v18

    goto :goto_28

    :cond_49
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_27

    :goto_28
    invoke-interface {v4, v1, v2}, Lxx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_2e
    check-cast v4, Lxx1;

    if-nez v3, :cond_4a

    :goto_29
    move/from16 v2, v25

    goto :goto_2a

    :cond_4a
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_29

    :goto_2a
    invoke-interface {v4, v1, v2}, Lxx1;->setStrokeLinecap(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_2f
    check-cast v4, Lxx1;

    if-nez v3, :cond_4b

    :goto_2b
    move/from16 v2, v25

    goto :goto_2c

    :cond_4b
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_2b

    :goto_2c
    invoke-interface {v4, v1, v2}, Lxx1;->setClipRule(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_30
    check-cast v4, Lxx1;

    if-nez v3, :cond_4c

    :goto_2d
    move-object/from16 v2, v18

    goto :goto_2e

    :cond_4c
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_2d

    :goto_2e
    invoke-interface {v4, v1, v2}, Lxx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_31
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_32
    check-cast v4, Lxx1;

    if-nez v3, :cond_4d

    :goto_2f
    move-object/from16 v2, v18

    goto :goto_30

    :cond_4d
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_2f

    :goto_30
    invoke-interface {v4, v1, v2}, Lxx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_33
    check-cast v4, Lxx1;

    if-nez v3, :cond_4e

    :goto_31
    move/from16 v2, v25

    goto :goto_32

    :cond_4e
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_31

    :goto_32
    invoke-interface {v4, v1, v2}, Lxx1;->setVectorEffect(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_34
    check-cast v4, Lxx1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Lxx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_46

    :pswitch_35
    check-cast v4, Lxx1;

    if-nez v3, :cond_4f

    const/4 v6, 0x0

    goto :goto_33

    :cond_4f
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_33
    invoke-interface {v4, v1, v6}, Lxx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    goto/16 :goto_46

    :pswitch_36
    check-cast v4, Lxx1;

    if-nez v3, :cond_50

    :goto_34
    move-object/from16 v2, v18

    goto :goto_35

    :cond_50
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_34

    :goto_35
    invoke-interface {v4, v1, v2}, Lxx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_37
    check-cast v4, Lxx1;

    if-nez v3, :cond_51

    :goto_36
    move-object/from16 v2, v18

    goto :goto_37

    :cond_51
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_36

    :goto_37
    invoke-interface {v4, v1, v2}, Lxx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_38
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_39
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setY2(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_3a
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setY1(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_3b
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setX2(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_3c
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setX1(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_46

    :pswitch_3d
    check-cast v4, Lxx1;

    if-nez v3, :cond_52

    const/4 v6, 0x0

    goto :goto_38

    :cond_52
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_38
    invoke-interface {v4, v1, v6}, Lxx1;->setStrokeDashoffset(Landroid/view/View;F)V

    goto/16 :goto_46

    :pswitch_3e
    check-cast v4, Lxx1;

    if-nez v3, :cond_53

    goto :goto_39

    :cond_53
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_39
    invoke-interface {v4, v1, v7}, Lxx1;->setFillOpacity(Landroid/view/View;F)V

    goto/16 :goto_46

    :pswitch_3f
    check-cast v4, Lxx1;

    if-nez v3, :cond_54

    :goto_3a
    move-object/from16 v2, v18

    goto :goto_3b

    :cond_54
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_3a

    :goto_3b
    invoke-interface {v4, v1, v2}, Lxx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_40
    check-cast v4, Lxx1;

    if-nez v3, :cond_55

    goto :goto_3c

    :cond_55
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_3c
    invoke-interface {v4, v1, v7}, Lxx1;->setStrokeOpacity(Landroid/view/View;F)V

    goto/16 :goto_46

    :pswitch_41
    check-cast v4, Lxx1;

    if-nez v3, :cond_56

    :goto_3d
    move/from16 v2, v24

    goto :goto_3e

    :cond_56
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v24

    goto :goto_3d

    :goto_3e
    invoke-interface {v4, v1, v2}, Lxx1;->setFillRule(Landroid/view/View;I)V

    goto :goto_46

    :pswitch_42
    check-cast v4, Lxx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lxx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_46

    :pswitch_43
    check-cast v4, Lxx1;

    if-nez v3, :cond_57

    :goto_3f
    move-object/from16 v2, v18

    goto :goto_40

    :cond_57
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_3f

    :goto_40
    invoke-interface {v4, v1, v2}, Lxx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_46

    :pswitch_44
    check-cast v4, Lxx1;

    if-nez v3, :cond_58

    :goto_41
    move-object/from16 v2, v18

    goto :goto_42

    :cond_58
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_41

    :goto_42
    invoke-interface {v4, v1, v2}, Lxx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_46

    :pswitch_45
    check-cast v4, Lxx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lxx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_46

    :pswitch_46
    check-cast v4, Lxx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lxx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_46

    :pswitch_47
    if-nez v3, :cond_59

    goto :goto_43

    :cond_59
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_43
    invoke-virtual {v4, v1, v7}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    goto :goto_46

    :pswitch_48
    check-cast v4, Lxx1;

    if-nez v3, :cond_5a

    :goto_44
    move-object/from16 v2, v18

    goto :goto_45

    :cond_5a
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_44

    :goto_45
    invoke-interface {v4, v1, v2}, Lxx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    :goto_46
    return-void

    :pswitch_49
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_3

    :goto_47
    move/from16 v8, v22

    goto/16 :goto_48

    :sswitch_38
    const-string v5, "strokeWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5b

    goto :goto_47

    :cond_5b
    const/16 v8, 0x21

    goto/16 :goto_48

    :sswitch_39
    const-string v5, "meetOrSlice"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5c

    goto :goto_47

    :cond_5c
    const/16 v8, 0x20

    goto/16 :goto_48

    :sswitch_3a
    const-string v5, "responsible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5d

    goto :goto_47

    :cond_5d
    const/16 v8, 0x1f

    goto/16 :goto_48

    :sswitch_3b
    const-string v5, "strokeLinejoin"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5e

    goto :goto_47

    :cond_5e
    const/16 v8, 0x1e

    goto/16 :goto_48

    :sswitch_3c
    const-string v5, "display"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5f

    goto :goto_47

    :cond_5f
    const/16 v8, 0x1d

    goto/16 :goto_48

    :sswitch_3d
    const-string v5, "strokeLinecap"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_60

    goto :goto_47

    :cond_60
    const/16 v8, 0x1c

    goto/16 :goto_48

    :sswitch_3e
    const-string v5, "clipRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_61

    goto :goto_47

    :cond_61
    const/16 v8, 0x1b

    goto/16 :goto_48

    :sswitch_3f
    const-string v5, "clipPath"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_62

    goto :goto_47

    :cond_62
    const/16 v8, 0x1a

    goto/16 :goto_48

    :sswitch_40
    const-string v5, "strokeDasharray"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_63

    goto :goto_47

    :cond_63
    const/16 v8, 0x19

    goto/16 :goto_48

    :sswitch_41
    const-string v5, "markerStart"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_64

    goto/16 :goto_47

    :cond_64
    const/16 v8, 0x18

    goto/16 :goto_48

    :sswitch_42
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_65

    goto/16 :goto_47

    :cond_65
    const/16 v8, 0x17

    goto/16 :goto_48

    :sswitch_43
    const-string v5, "vectorEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_66

    goto/16 :goto_47

    :cond_66
    const/16 v8, 0x16

    goto/16 :goto_48

    :sswitch_44
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_67

    goto/16 :goto_47

    :cond_67
    const/16 v8, 0x15

    goto/16 :goto_48

    :sswitch_45
    const-string v5, "align"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_68

    goto/16 :goto_47

    :cond_68
    const/16 v8, 0x14

    goto/16 :goto_48

    :sswitch_46
    const-string v5, "strokeMiterlimit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_69

    goto/16 :goto_47

    :cond_69
    const/16 v8, 0x13

    goto/16 :goto_48

    :sswitch_47
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6a

    goto/16 :goto_47

    :cond_6a
    const/16 v8, 0x12

    goto/16 :goto_48

    :sswitch_48
    const-string v5, "mask"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6b

    goto/16 :goto_47

    :cond_6b
    const/16 v8, 0x11

    goto/16 :goto_48

    :sswitch_49
    const-string v5, "fill"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6c

    goto/16 :goto_47

    :cond_6c
    const/16 v8, 0x10

    goto/16 :goto_48

    :sswitch_4a
    const-string v5, "src"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6d

    goto/16 :goto_47

    :cond_6d
    const/16 v8, 0xf

    goto/16 :goto_48

    :sswitch_4b
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6e

    goto/16 :goto_47

    :cond_6e
    const/16 v8, 0xe

    goto/16 :goto_48

    :sswitch_4c
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6f

    goto/16 :goto_47

    :cond_6f
    const/16 v8, 0xd

    goto/16 :goto_48

    :sswitch_4d
    const-string v5, "strokeDashoffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_70

    goto/16 :goto_47

    :cond_70
    const/16 v8, 0xc

    goto/16 :goto_48

    :sswitch_4e
    const-string v5, "fillOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7c

    goto/16 :goto_47

    :sswitch_4f
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_71

    goto/16 :goto_47

    :cond_71
    move v8, v10

    goto/16 :goto_48

    :sswitch_50
    const-string v5, "strokeOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_72

    goto/16 :goto_47

    :cond_72
    move v8, v11

    goto/16 :goto_48

    :sswitch_51
    const-string v5, "fillRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_73

    goto/16 :goto_47

    :cond_73
    move v8, v12

    goto/16 :goto_48

    :sswitch_52
    const-string v5, "stroke"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_74

    goto/16 :goto_47

    :cond_74
    move/from16 v8, v16

    goto :goto_48

    :sswitch_53
    const-string v5, "markerMid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_75

    goto/16 :goto_47

    :cond_75
    move/from16 v8, v17

    goto :goto_48

    :sswitch_54
    const-string v5, "markerEnd"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_76

    goto/16 :goto_47

    :cond_76
    move/from16 v8, v23

    goto :goto_48

    :sswitch_55
    const-string v5, "propList"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_77

    goto/16 :goto_47

    :cond_77
    move/from16 v8, v19

    goto :goto_48

    :sswitch_56
    const-string v5, "matrix"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_78

    goto/16 :goto_47

    :cond_78
    move/from16 v8, v20

    goto :goto_48

    :sswitch_57
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_79

    goto/16 :goto_47

    :cond_79
    move/from16 v8, v21

    goto :goto_48

    :sswitch_58
    const-string v5, "opacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7a

    goto/16 :goto_47

    :cond_7a
    move/from16 v8, v24

    goto :goto_48

    :sswitch_59
    const-string v5, "filter"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7b

    goto/16 :goto_47

    :cond_7b
    move/from16 v8, v25

    :cond_7c
    :goto_48
    packed-switch v8, :pswitch_data_4

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_70

    :pswitch_4a
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_70

    :pswitch_4b
    check-cast v4, Lwx1;

    if-nez v3, :cond_7d

    :goto_49
    move/from16 v2, v25

    goto :goto_4a

    :cond_7d
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_49

    :goto_4a
    invoke-interface {v4, v1, v2}, Lwx1;->setMeetOrSlice(Landroid/view/View;I)V

    goto/16 :goto_70

    :pswitch_4c
    check-cast v4, Lwx1;

    if-nez v3, :cond_7e

    :goto_4b
    move/from16 v2, v25

    goto :goto_4c

    :cond_7e
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    goto :goto_4b

    :goto_4c
    invoke-interface {v4, v1, v2}, Lwx1;->setResponsible(Landroid/view/View;Z)V

    goto/16 :goto_70

    :pswitch_4d
    check-cast v4, Lwx1;

    if-nez v3, :cond_7f

    :goto_4d
    move/from16 v2, v25

    goto :goto_4e

    :cond_7f
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_4d

    :goto_4e
    invoke-interface {v4, v1, v2}, Lwx1;->setStrokeLinejoin(Landroid/view/View;I)V

    goto/16 :goto_70

    :pswitch_4e
    check-cast v4, Lwx1;

    if-nez v3, :cond_80

    :goto_4f
    move-object/from16 v2, v18

    goto :goto_50

    :cond_80
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_4f

    :goto_50
    invoke-interface {v4, v1, v2}, Lwx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_4f
    check-cast v4, Lwx1;

    if-nez v3, :cond_81

    :goto_51
    move/from16 v2, v25

    goto :goto_52

    :cond_81
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_51

    :goto_52
    invoke-interface {v4, v1, v2}, Lwx1;->setStrokeLinecap(Landroid/view/View;I)V

    goto/16 :goto_70

    :pswitch_50
    check-cast v4, Lwx1;

    if-nez v3, :cond_82

    :goto_53
    move/from16 v2, v25

    goto :goto_54

    :cond_82
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_53

    :goto_54
    invoke-interface {v4, v1, v2}, Lwx1;->setClipRule(Landroid/view/View;I)V

    goto/16 :goto_70

    :pswitch_51
    check-cast v4, Lwx1;

    if-nez v3, :cond_83

    :goto_55
    move-object/from16 v2, v18

    goto :goto_56

    :cond_83
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_55

    :goto_56
    invoke-interface {v4, v1, v2}, Lwx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_52
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_70

    :pswitch_53
    check-cast v4, Lwx1;

    if-nez v3, :cond_84

    :goto_57
    move-object/from16 v2, v18

    goto :goto_58

    :cond_84
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_57

    :goto_58
    invoke-interface {v4, v1, v2}, Lwx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_54
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_70

    :pswitch_55
    check-cast v4, Lwx1;

    if-nez v3, :cond_85

    :goto_59
    move/from16 v2, v25

    goto :goto_5a

    :cond_85
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_59

    :goto_5a
    invoke-interface {v4, v1, v2}, Lwx1;->setVectorEffect(Landroid/view/View;I)V

    goto/16 :goto_70

    :pswitch_56
    check-cast v4, Lwx1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Lwx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_70

    :pswitch_57
    check-cast v4, Lwx1;

    if-nez v3, :cond_86

    :goto_5b
    move-object/from16 v2, v18

    goto :goto_5c

    :cond_86
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_5b

    :goto_5c
    invoke-interface {v4, v1, v2}, Lwx1;->setAlign(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_58
    check-cast v4, Lwx1;

    if-nez v3, :cond_87

    const/4 v6, 0x0

    goto :goto_5d

    :cond_87
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_5d
    invoke-interface {v4, v1, v6}, Lwx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    goto/16 :goto_70

    :pswitch_59
    check-cast v4, Lwx1;

    if-nez v3, :cond_88

    :goto_5e
    move-object/from16 v2, v18

    goto :goto_5f

    :cond_88
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_5e

    :goto_5f
    invoke-interface {v4, v1, v2}, Lwx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_5a
    check-cast v4, Lwx1;

    if-nez v3, :cond_89

    :goto_60
    move-object/from16 v2, v18

    goto :goto_61

    :cond_89
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_60

    :goto_61
    invoke-interface {v4, v1, v2}, Lwx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_5b
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_70

    :pswitch_5c
    check-cast v4, Lwx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, Lwx1;->setSrc(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_70

    :pswitch_5d
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_70

    :pswitch_5e
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_70

    :pswitch_5f
    check-cast v4, Lwx1;

    if-nez v3, :cond_8a

    const/4 v6, 0x0

    goto :goto_62

    :cond_8a
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_62
    invoke-interface {v4, v1, v6}, Lwx1;->setStrokeDashoffset(Landroid/view/View;F)V

    goto/16 :goto_70

    :pswitch_60
    check-cast v4, Lwx1;

    if-nez v3, :cond_8b

    goto :goto_63

    :cond_8b
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_63
    invoke-interface {v4, v1, v7}, Lwx1;->setFillOpacity(Landroid/view/View;F)V

    goto/16 :goto_70

    :pswitch_61
    check-cast v4, Lwx1;

    if-nez v3, :cond_8c

    :goto_64
    move-object/from16 v2, v18

    goto :goto_65

    :cond_8c
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_64

    :goto_65
    invoke-interface {v4, v1, v2}, Lwx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_70

    :pswitch_62
    check-cast v4, Lwx1;

    if-nez v3, :cond_8d

    goto :goto_66

    :cond_8d
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_66
    invoke-interface {v4, v1, v7}, Lwx1;->setStrokeOpacity(Landroid/view/View;F)V

    goto/16 :goto_70

    :pswitch_63
    check-cast v4, Lwx1;

    if-nez v3, :cond_8e

    :goto_67
    move/from16 v2, v24

    goto :goto_68

    :cond_8e
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v24

    goto :goto_67

    :goto_68
    invoke-interface {v4, v1, v2}, Lwx1;->setFillRule(Landroid/view/View;I)V

    goto/16 :goto_70

    :pswitch_64
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_70

    :pswitch_65
    check-cast v4, Lwx1;

    if-nez v3, :cond_8f

    :goto_69
    move-object/from16 v2, v18

    goto :goto_6a

    :cond_8f
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_69

    :goto_6a
    invoke-interface {v4, v1, v2}, Lwx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_70

    :pswitch_66
    check-cast v4, Lwx1;

    if-nez v3, :cond_90

    :goto_6b
    move-object/from16 v2, v18

    goto :goto_6c

    :cond_90
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_6b

    :goto_6c
    invoke-interface {v4, v1, v2}, Lwx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_70

    :pswitch_67
    check-cast v4, Lwx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lwx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_70

    :pswitch_68
    check-cast v4, Lwx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lwx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_70

    :pswitch_69
    check-cast v4, Lwx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lwx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_70

    :pswitch_6a
    if-nez v3, :cond_91

    goto :goto_6d

    :cond_91
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_6d
    invoke-virtual {v4, v1, v7}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    goto :goto_70

    :pswitch_6b
    check-cast v4, Lwx1;

    if-nez v3, :cond_92

    :goto_6e
    move-object/from16 v2, v18

    goto :goto_6f

    :cond_92
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_6e

    :goto_6f
    invoke-interface {v4, v1, v2}, Lwx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    :goto_70
    return-void

    :pswitch_6c
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_4

    :goto_71
    move/from16 v8, v22

    goto/16 :goto_72

    :sswitch_5a
    const-string v5, "strokeWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_93

    goto :goto_71

    :cond_93
    const/16 v8, 0x1d

    goto/16 :goto_72

    :sswitch_5b
    const-string v5, "responsible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_94

    goto :goto_71

    :cond_94
    const/16 v8, 0x1c

    goto/16 :goto_72

    :sswitch_5c
    const-string v5, "strokeLinejoin"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_95

    goto :goto_71

    :cond_95
    const/16 v8, 0x1b

    goto/16 :goto_72

    :sswitch_5d
    const-string v5, "display"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_96

    goto :goto_71

    :cond_96
    const/16 v8, 0x1a

    goto/16 :goto_72

    :sswitch_5e
    const-string v5, "strokeLinecap"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_97

    goto :goto_71

    :cond_97
    const/16 v8, 0x19

    goto/16 :goto_72

    :sswitch_5f
    const-string v5, "clipRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_98

    goto :goto_71

    :cond_98
    const/16 v8, 0x18

    goto/16 :goto_72

    :sswitch_60
    const-string v5, "clipPath"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_99

    goto :goto_71

    :cond_99
    const/16 v8, 0x17

    goto/16 :goto_72

    :sswitch_61
    const-string v5, "strokeDasharray"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9a

    goto :goto_71

    :cond_9a
    const/16 v8, 0x16

    goto/16 :goto_72

    :sswitch_62
    const-string v5, "fontSize"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9b

    goto :goto_71

    :cond_9b
    const/16 v8, 0x15

    goto/16 :goto_72

    :sswitch_63
    const-string v5, "markerStart"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9c

    goto/16 :goto_71

    :cond_9c
    const/16 v8, 0x14

    goto/16 :goto_72

    :sswitch_64
    const-string v5, "vectorEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9d

    goto/16 :goto_71

    :cond_9d
    const/16 v8, 0x13

    goto/16 :goto_72

    :sswitch_65
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9e

    goto/16 :goto_71

    :cond_9e
    const/16 v8, 0x12

    goto/16 :goto_72

    :sswitch_66
    const-string v5, "strokeMiterlimit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9f

    goto/16 :goto_71

    :cond_9f
    const/16 v8, 0x11

    goto/16 :goto_72

    :sswitch_67
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a0

    goto/16 :goto_71

    :cond_a0
    const/16 v8, 0x10

    goto/16 :goto_72

    :sswitch_68
    const-string v5, "mask"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a1

    goto/16 :goto_71

    :cond_a1
    const/16 v8, 0xf

    goto/16 :goto_72

    :sswitch_69
    const-string v5, "font"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a2

    goto/16 :goto_71

    :cond_a2
    const/16 v8, 0xe

    goto/16 :goto_72

    :sswitch_6a
    const-string v5, "fill"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a3

    goto/16 :goto_71

    :cond_a3
    const/16 v8, 0xd

    goto/16 :goto_72

    :sswitch_6b
    const-string v5, "strokeDashoffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a4

    goto/16 :goto_71

    :cond_a4
    const/16 v8, 0xc

    goto/16 :goto_72

    :sswitch_6c
    const-string v5, "fillOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b0

    goto/16 :goto_71

    :sswitch_6d
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a5

    goto/16 :goto_71

    :cond_a5
    move v8, v10

    goto/16 :goto_72

    :sswitch_6e
    const-string v5, "strokeOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a6

    goto/16 :goto_71

    :cond_a6
    move v8, v11

    goto/16 :goto_72

    :sswitch_6f
    const-string v5, "fillRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a7

    goto/16 :goto_71

    :cond_a7
    move v8, v12

    goto/16 :goto_72

    :sswitch_70
    const-string v5, "fontWeight"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a8

    goto/16 :goto_71

    :cond_a8
    move/from16 v8, v16

    goto :goto_72

    :sswitch_71
    const-string v5, "stroke"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a9

    goto/16 :goto_71

    :cond_a9
    move/from16 v8, v17

    goto :goto_72

    :sswitch_72
    const-string v5, "markerMid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_aa

    goto/16 :goto_71

    :cond_aa
    move/from16 v8, v23

    goto :goto_72

    :sswitch_73
    const-string v5, "markerEnd"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ab

    goto/16 :goto_71

    :cond_ab
    move/from16 v8, v19

    goto :goto_72

    :sswitch_74
    const-string v5, "propList"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ac

    goto/16 :goto_71

    :cond_ac
    move/from16 v8, v20

    goto :goto_72

    :sswitch_75
    const-string v5, "matrix"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ad

    goto/16 :goto_71

    :cond_ad
    move/from16 v8, v21

    goto :goto_72

    :sswitch_76
    const-string v5, "opacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ae

    goto/16 :goto_71

    :cond_ae
    move/from16 v8, v24

    goto :goto_72

    :sswitch_77
    const-string v5, "filter"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_af

    goto/16 :goto_71

    :cond_af
    move/from16 v8, v25

    :cond_b0
    :goto_72
    packed-switch v8, :pswitch_data_5

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_96

    :pswitch_6d
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_96

    :pswitch_6e
    check-cast v4, Lvx1;

    if-nez v3, :cond_b1

    :goto_73
    move/from16 v2, v25

    goto :goto_74

    :cond_b1
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    goto :goto_73

    :goto_74
    invoke-interface {v4, v1, v2}, Lvx1;->setResponsible(Landroid/view/View;Z)V

    goto/16 :goto_96

    :pswitch_6f
    check-cast v4, Lvx1;

    if-nez v3, :cond_b2

    :goto_75
    move/from16 v2, v25

    goto :goto_76

    :cond_b2
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_75

    :goto_76
    invoke-interface {v4, v1, v2}, Lvx1;->setStrokeLinejoin(Landroid/view/View;I)V

    goto/16 :goto_96

    :pswitch_70
    check-cast v4, Lvx1;

    if-nez v3, :cond_b3

    :goto_77
    move-object/from16 v2, v18

    goto :goto_78

    :cond_b3
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_77

    :goto_78
    invoke-interface {v4, v1, v2}, Lvx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_96

    :pswitch_71
    check-cast v4, Lvx1;

    if-nez v3, :cond_b4

    :goto_79
    move/from16 v2, v25

    goto :goto_7a

    :cond_b4
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_79

    :goto_7a
    invoke-interface {v4, v1, v2}, Lvx1;->setStrokeLinecap(Landroid/view/View;I)V

    goto/16 :goto_96

    :pswitch_72
    check-cast v4, Lvx1;

    if-nez v3, :cond_b5

    :goto_7b
    move/from16 v2, v25

    goto :goto_7c

    :cond_b5
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_7b

    :goto_7c
    invoke-interface {v4, v1, v2}, Lvx1;->setClipRule(Landroid/view/View;I)V

    goto/16 :goto_96

    :pswitch_73
    check-cast v4, Lvx1;

    if-nez v3, :cond_b6

    :goto_7d
    move-object/from16 v2, v18

    goto :goto_7e

    :cond_b6
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_7d

    :goto_7e
    invoke-interface {v4, v1, v2}, Lvx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_96

    :pswitch_74
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_96

    :pswitch_75
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_96

    :pswitch_76
    check-cast v4, Lvx1;

    if-nez v3, :cond_b7

    :goto_7f
    move-object/from16 v2, v18

    goto :goto_80

    :cond_b7
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_7f

    :goto_80
    invoke-interface {v4, v1, v2}, Lvx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_96

    :pswitch_77
    check-cast v4, Lvx1;

    if-nez v3, :cond_b8

    :goto_81
    move/from16 v2, v25

    goto :goto_82

    :cond_b8
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_81

    :goto_82
    invoke-interface {v4, v1, v2}, Lvx1;->setVectorEffect(Landroid/view/View;I)V

    goto/16 :goto_96

    :pswitch_78
    check-cast v4, Lvx1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Lvx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_96

    :pswitch_79
    check-cast v4, Lvx1;

    if-nez v3, :cond_b9

    const/4 v6, 0x0

    goto :goto_83

    :cond_b9
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_83
    invoke-interface {v4, v1, v6}, Lvx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    goto/16 :goto_96

    :pswitch_7a
    check-cast v4, Lvx1;

    if-nez v3, :cond_ba

    :goto_84
    move-object/from16 v2, v18

    goto :goto_85

    :cond_ba
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_84

    :goto_85
    invoke-interface {v4, v1, v2}, Lvx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_96

    :pswitch_7b
    check-cast v4, Lvx1;

    if-nez v3, :cond_bb

    :goto_86
    move-object/from16 v2, v18

    goto :goto_87

    :cond_bb
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_86

    :goto_87
    invoke-interface {v4, v1, v2}, Lvx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_96

    :pswitch_7c
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_96

    :pswitch_7d
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_96

    :pswitch_7e
    check-cast v4, Lvx1;

    if-nez v3, :cond_bc

    const/4 v6, 0x0

    goto :goto_88

    :cond_bc
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_88
    invoke-interface {v4, v1, v6}, Lvx1;->setStrokeDashoffset(Landroid/view/View;F)V

    goto/16 :goto_96

    :pswitch_7f
    check-cast v4, Lvx1;

    if-nez v3, :cond_bd

    goto :goto_89

    :cond_bd
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_89
    invoke-interface {v4, v1, v7}, Lvx1;->setFillOpacity(Landroid/view/View;F)V

    goto/16 :goto_96

    :pswitch_80
    check-cast v4, Lvx1;

    if-nez v3, :cond_be

    :goto_8a
    move-object/from16 v2, v18

    goto :goto_8b

    :cond_be
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_8a

    :goto_8b
    invoke-interface {v4, v1, v2}, Lvx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_96

    :pswitch_81
    check-cast v4, Lvx1;

    if-nez v3, :cond_bf

    goto :goto_8c

    :cond_bf
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_8c
    invoke-interface {v4, v1, v7}, Lvx1;->setStrokeOpacity(Landroid/view/View;F)V

    goto/16 :goto_96

    :pswitch_82
    check-cast v4, Lvx1;

    if-nez v3, :cond_c0

    :goto_8d
    move/from16 v2, v24

    goto :goto_8e

    :cond_c0
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v24

    goto :goto_8d

    :goto_8e
    invoke-interface {v4, v1, v2}, Lvx1;->setFillRule(Landroid/view/View;I)V

    goto/16 :goto_96

    :pswitch_83
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_96

    :pswitch_84
    check-cast v4, Lvx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lvx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_96

    :pswitch_85
    check-cast v4, Lvx1;

    if-nez v3, :cond_c1

    :goto_8f
    move-object/from16 v2, v18

    goto :goto_90

    :cond_c1
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_8f

    :goto_90
    invoke-interface {v4, v1, v2}, Lvx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_96

    :pswitch_86
    check-cast v4, Lvx1;

    if-nez v3, :cond_c2

    :goto_91
    move-object/from16 v2, v18

    goto :goto_92

    :cond_c2
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_91

    :goto_92
    invoke-interface {v4, v1, v2}, Lvx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_96

    :pswitch_87
    check-cast v4, Lvx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lvx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_96

    :pswitch_88
    check-cast v4, Lvx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lvx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_96

    :pswitch_89
    if-nez v3, :cond_c3

    goto :goto_93

    :cond_c3
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_93
    invoke-virtual {v4, v1, v7}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    goto :goto_96

    :pswitch_8a
    check-cast v4, Lvx1;

    if-nez v3, :cond_c4

    :goto_94
    move-object/from16 v2, v18

    goto :goto_95

    :cond_c4
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_94

    :goto_95
    invoke-interface {v4, v1, v2}, Lvx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    :goto_96
    return-void

    :pswitch_8b
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_5

    :goto_97
    move/from16 v8, v22

    goto/16 :goto_98

    :sswitch_78
    const-string v5, "strokeWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c5

    goto :goto_97

    :cond_c5
    const/16 v8, 0x21

    goto/16 :goto_98

    :sswitch_79
    const-string v5, "responsible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c6

    goto :goto_97

    :cond_c6
    const/16 v8, 0x20

    goto/16 :goto_98

    :sswitch_7a
    const-string v5, "strokeLinejoin"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c7

    goto :goto_97

    :cond_c7
    const/16 v8, 0x1f

    goto/16 :goto_98

    :sswitch_7b
    const-string v5, "display"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c8

    goto :goto_97

    :cond_c8
    const/16 v8, 0x1e

    goto/16 :goto_98

    :sswitch_7c
    const-string v5, "strokeLinecap"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c9

    goto :goto_97

    :cond_c9
    const/16 v8, 0x1d

    goto/16 :goto_98

    :sswitch_7d
    const-string v5, "clipRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ca

    goto :goto_97

    :cond_ca
    const/16 v8, 0x1c

    goto/16 :goto_98

    :sswitch_7e
    const-string v5, "clipPath"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cb

    goto :goto_97

    :cond_cb
    const/16 v8, 0x1b

    goto/16 :goto_98

    :sswitch_7f
    const-string v5, "strokeDasharray"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cc

    goto :goto_97

    :cond_cc
    const/16 v8, 0x1a

    goto/16 :goto_98

    :sswitch_80
    const-string v5, "fontSize"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cd

    goto :goto_97

    :cond_cd
    const/16 v8, 0x19

    goto/16 :goto_98

    :sswitch_81
    const-string v5, "markerStart"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ce

    goto/16 :goto_97

    :cond_ce
    const/16 v8, 0x18

    goto/16 :goto_98

    :sswitch_82
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cf

    goto/16 :goto_97

    :cond_cf
    const/16 v8, 0x17

    goto/16 :goto_98

    :sswitch_83
    const-string v5, "vectorEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d0

    goto/16 :goto_97

    :cond_d0
    const/16 v8, 0x16

    goto/16 :goto_98

    :sswitch_84
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d1

    goto/16 :goto_97

    :cond_d1
    const/16 v8, 0x15

    goto/16 :goto_98

    :sswitch_85
    const-string v5, "strokeMiterlimit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d2

    goto/16 :goto_97

    :cond_d2
    const/16 v8, 0x14

    goto/16 :goto_98

    :sswitch_86
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d3

    goto/16 :goto_97

    :cond_d3
    const/16 v8, 0x13

    goto/16 :goto_98

    :sswitch_87
    const-string v5, "mask"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d4

    goto/16 :goto_97

    :cond_d4
    const/16 v8, 0x12

    goto/16 :goto_98

    :sswitch_88
    const-string v5, "font"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d5

    goto/16 :goto_97

    :cond_d5
    const/16 v8, 0x11

    goto/16 :goto_98

    :sswitch_89
    const-string v5, "fill"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d6

    goto/16 :goto_97

    :cond_d6
    const/16 v8, 0x10

    goto/16 :goto_98

    :sswitch_8a
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d7

    goto/16 :goto_97

    :cond_d7
    const/16 v8, 0xf

    goto/16 :goto_98

    :sswitch_8b
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d8

    goto/16 :goto_97

    :cond_d8
    const/16 v8, 0xe

    goto/16 :goto_98

    :sswitch_8c
    const-string v5, "strokeDashoffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d9

    goto/16 :goto_97

    :cond_d9
    const/16 v8, 0xd

    goto/16 :goto_98

    :sswitch_8d
    const-string v5, "fillOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_da

    goto/16 :goto_97

    :cond_da
    const/16 v8, 0xc

    goto/16 :goto_98

    :sswitch_8e
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e6

    goto/16 :goto_97

    :sswitch_8f
    const-string v5, "strokeOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_db

    goto/16 :goto_97

    :cond_db
    move v8, v10

    goto/16 :goto_98

    :sswitch_90
    const-string v5, "fillRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_dc

    goto/16 :goto_97

    :cond_dc
    move v8, v11

    goto/16 :goto_98

    :sswitch_91
    const-string v5, "fontWeight"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_dd

    goto/16 :goto_97

    :cond_dd
    move v8, v12

    goto/16 :goto_98

    :sswitch_92
    const-string v5, "stroke"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_de

    goto/16 :goto_97

    :cond_de
    move/from16 v8, v16

    goto :goto_98

    :sswitch_93
    const-string v5, "markerMid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_df

    goto/16 :goto_97

    :cond_df
    move/from16 v8, v17

    goto :goto_98

    :sswitch_94
    const-string v5, "markerEnd"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e0

    goto/16 :goto_97

    :cond_e0
    move/from16 v8, v23

    goto :goto_98

    :sswitch_95
    const-string v5, "propList"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e1

    goto/16 :goto_97

    :cond_e1
    move/from16 v8, v19

    goto :goto_98

    :sswitch_96
    const-string v5, "matrix"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e2

    goto/16 :goto_97

    :cond_e2
    move/from16 v8, v20

    goto :goto_98

    :sswitch_97
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e3

    goto/16 :goto_97

    :cond_e3
    move/from16 v8, v21

    goto :goto_98

    :sswitch_98
    const-string v5, "opacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e4

    goto/16 :goto_97

    :cond_e4
    move/from16 v8, v24

    goto :goto_98

    :sswitch_99
    const-string v5, "filter"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e5

    goto/16 :goto_97

    :cond_e5
    move/from16 v8, v25

    :cond_e6
    :goto_98
    packed-switch v8, :pswitch_data_6

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_bc

    :pswitch_8c
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_8d
    check-cast v4, Lux1;

    if-nez v3, :cond_e7

    :goto_99
    move/from16 v2, v25

    goto :goto_9a

    :cond_e7
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    goto :goto_99

    :goto_9a
    invoke-interface {v4, v1, v2}, Lux1;->setResponsible(Landroid/view/View;Z)V

    goto/16 :goto_bc

    :pswitch_8e
    check-cast v4, Lux1;

    if-nez v3, :cond_e8

    :goto_9b
    move/from16 v2, v25

    goto :goto_9c

    :cond_e8
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_9b

    :goto_9c
    invoke-interface {v4, v1, v2}, Lux1;->setStrokeLinejoin(Landroid/view/View;I)V

    goto/16 :goto_bc

    :pswitch_8f
    check-cast v4, Lux1;

    if-nez v3, :cond_e9

    :goto_9d
    move-object/from16 v2, v18

    goto :goto_9e

    :cond_e9
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_9d

    :goto_9e
    invoke-interface {v4, v1, v2}, Lux1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_bc

    :pswitch_90
    check-cast v4, Lux1;

    if-nez v3, :cond_ea

    :goto_9f
    move/from16 v2, v25

    goto :goto_a0

    :cond_ea
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_9f

    :goto_a0
    invoke-interface {v4, v1, v2}, Lux1;->setStrokeLinecap(Landroid/view/View;I)V

    goto/16 :goto_bc

    :pswitch_91
    check-cast v4, Lux1;

    if-nez v3, :cond_eb

    :goto_a1
    move/from16 v2, v25

    goto :goto_a2

    :cond_eb
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_a1

    :goto_a2
    invoke-interface {v4, v1, v2}, Lux1;->setClipRule(Landroid/view/View;I)V

    goto/16 :goto_bc

    :pswitch_92
    check-cast v4, Lux1;

    if-nez v3, :cond_ec

    :goto_a3
    move-object/from16 v2, v18

    goto :goto_a4

    :cond_ec
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_a3

    :goto_a4
    invoke-interface {v4, v1, v2}, Lux1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_bc

    :pswitch_93
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_94
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_95
    check-cast v4, Lux1;

    if-nez v3, :cond_ed

    :goto_a5
    move-object/from16 v2, v18

    goto :goto_a6

    :cond_ed
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_a5

    :goto_a6
    invoke-interface {v4, v1, v2}, Lux1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_bc

    :pswitch_96
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_97
    check-cast v4, Lux1;

    if-nez v3, :cond_ee

    :goto_a7
    move/from16 v2, v25

    goto :goto_a8

    :cond_ee
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_a7

    :goto_a8
    invoke-interface {v4, v1, v2}, Lux1;->setVectorEffect(Landroid/view/View;I)V

    goto/16 :goto_bc

    :pswitch_98
    check-cast v4, Lux1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Lux1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_bc

    :pswitch_99
    check-cast v4, Lux1;

    if-nez v3, :cond_ef

    const/4 v6, 0x0

    goto :goto_a9

    :cond_ef
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_a9
    invoke-interface {v4, v1, v6}, Lux1;->setStrokeMiterlimit(Landroid/view/View;F)V

    goto/16 :goto_bc

    :pswitch_9a
    check-cast v4, Lux1;

    if-nez v3, :cond_f0

    :goto_aa
    move-object/from16 v2, v18

    goto :goto_ab

    :cond_f0
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_aa

    :goto_ab
    invoke-interface {v4, v1, v2}, Lux1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_bc

    :pswitch_9b
    check-cast v4, Lux1;

    if-nez v3, :cond_f1

    :goto_ac
    move-object/from16 v2, v18

    goto :goto_ad

    :cond_f1
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_ac

    :goto_ad
    invoke-interface {v4, v1, v2}, Lux1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_bc

    :pswitch_9c
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_9d
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_9e
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_9f
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_a0
    check-cast v4, Lux1;

    if-nez v3, :cond_f2

    const/4 v6, 0x0

    goto :goto_ae

    :cond_f2
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_ae
    invoke-interface {v4, v1, v6}, Lux1;->setStrokeDashoffset(Landroid/view/View;F)V

    goto/16 :goto_bc

    :pswitch_a1
    check-cast v4, Lux1;

    if-nez v3, :cond_f3

    goto :goto_af

    :cond_f3
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_af
    invoke-interface {v4, v1, v7}, Lux1;->setFillOpacity(Landroid/view/View;F)V

    goto/16 :goto_bc

    :pswitch_a2
    check-cast v4, Lux1;

    if-nez v3, :cond_f4

    :goto_b0
    move-object/from16 v2, v18

    goto :goto_b1

    :cond_f4
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_b0

    :goto_b1
    invoke-interface {v4, v1, v2}, Lux1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_bc

    :pswitch_a3
    check-cast v4, Lux1;

    if-nez v3, :cond_f5

    goto :goto_b2

    :cond_f5
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_b2
    invoke-interface {v4, v1, v7}, Lux1;->setStrokeOpacity(Landroid/view/View;F)V

    goto/16 :goto_bc

    :pswitch_a4
    check-cast v4, Lux1;

    if-nez v3, :cond_f6

    :goto_b3
    move/from16 v2, v24

    goto :goto_b4

    :cond_f6
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v24

    goto :goto_b3

    :goto_b4
    invoke-interface {v4, v1, v2}, Lux1;->setFillRule(Landroid/view/View;I)V

    goto/16 :goto_bc

    :pswitch_a5
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_bc

    :pswitch_a6
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_bc

    :pswitch_a7
    check-cast v4, Lux1;

    if-nez v3, :cond_f7

    :goto_b5
    move-object/from16 v2, v18

    goto :goto_b6

    :cond_f7
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_b5

    :goto_b6
    invoke-interface {v4, v1, v2}, Lux1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_bc

    :pswitch_a8
    check-cast v4, Lux1;

    if-nez v3, :cond_f8

    :goto_b7
    move-object/from16 v2, v18

    goto :goto_b8

    :cond_f8
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_b7

    :goto_b8
    invoke-interface {v4, v1, v2}, Lux1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_bc

    :pswitch_a9
    check-cast v4, Lux1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lux1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_bc

    :pswitch_aa
    check-cast v4, Lux1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lux1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_bc

    :pswitch_ab
    check-cast v4, Lux1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lux1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_bc

    :pswitch_ac
    if-nez v3, :cond_f9

    goto :goto_b9

    :cond_f9
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_b9
    invoke-virtual {v4, v1, v7}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    goto :goto_bc

    :pswitch_ad
    check-cast v4, Lux1;

    if-nez v3, :cond_fa

    :goto_ba
    move-object/from16 v2, v18

    goto :goto_bb

    :cond_fa
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_ba

    :goto_bb
    invoke-interface {v4, v1, v2}, Lux1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    :goto_bc
    return-void

    :pswitch_ae
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_6

    :goto_bd
    move/from16 v17, v22

    goto :goto_be

    :sswitch_9a
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_101

    goto :goto_bd

    :sswitch_9b
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_fb

    goto :goto_bd

    :cond_fb
    move/from16 v17, v23

    goto :goto_be

    :sswitch_9c
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_fc

    goto :goto_bd

    :cond_fc
    move/from16 v17, v19

    goto :goto_be

    :sswitch_9d
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_fd

    goto :goto_bd

    :cond_fd
    move/from16 v17, v20

    goto :goto_be

    :sswitch_9e
    const-string v5, "filterUnits"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_fe

    goto :goto_bd

    :cond_fe
    move/from16 v17, v21

    goto :goto_be

    :sswitch_9f
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ff

    goto :goto_bd

    :cond_ff
    move/from16 v17, v24

    goto :goto_be

    :sswitch_a0
    const-string v5, "primitiveUnits"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_100

    goto :goto_bd

    :cond_100
    move/from16 v17, v25

    :cond_101
    :goto_be
    packed-switch v17, :pswitch_data_7

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_c1

    :pswitch_af
    check-cast v4, Ltx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Ltx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c1

    :pswitch_b0
    check-cast v4, Ltx1;

    if-nez v3, :cond_102

    :goto_bf
    move-object/from16 v2, v18

    goto :goto_c0

    :cond_102
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_bf

    :goto_c0
    invoke-interface {v4, v1, v2}, Ltx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_c1

    :pswitch_b1
    check-cast v4, Ltx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Ltx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c1

    :pswitch_b2
    check-cast v4, Ltx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Ltx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c1

    :pswitch_b3
    check-cast v4, Ltx1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Ltx1;->setFilterUnits(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_c1

    :pswitch_b4
    check-cast v4, Ltx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Ltx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c1

    :pswitch_b5
    check-cast v4, Ltx1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Ltx1;->setPrimitiveUnits(Landroid/view/View;Ljava/lang/String;)V

    :goto_c1
    return-void

    :pswitch_b6
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_7

    :goto_c2
    move/from16 v16, v22

    goto/16 :goto_c3

    :sswitch_a1
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10a

    goto :goto_c2

    :sswitch_a2
    const-string v5, "in1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_103

    goto :goto_c2

    :cond_103
    move/from16 v16, v17

    goto :goto_c3

    :sswitch_a3
    const-string v5, "dy"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_104

    goto :goto_c2

    :cond_104
    move/from16 v16, v23

    goto :goto_c3

    :sswitch_a4
    const-string v5, "dx"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_105

    goto :goto_c2

    :cond_105
    move/from16 v16, v19

    goto :goto_c3

    :sswitch_a5
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_106

    goto :goto_c2

    :cond_106
    move/from16 v16, v20

    goto :goto_c3

    :sswitch_a6
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_107

    goto :goto_c2

    :cond_107
    move/from16 v16, v21

    goto :goto_c3

    :sswitch_a7
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_108

    goto :goto_c2

    :cond_108
    move/from16 v16, v24

    goto :goto_c3

    :sswitch_a8
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_109

    goto :goto_c2

    :cond_109
    move/from16 v16, v25

    :cond_10a
    :goto_c3
    packed-switch v16, :pswitch_data_8

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_c8

    :pswitch_b7
    check-cast v4, Lsx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lsx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c8

    :pswitch_b8
    check-cast v4, Lsx1;

    if-nez v3, :cond_10b

    :goto_c4
    move-object/from16 v2, v18

    goto :goto_c5

    :cond_10b
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_c4

    :goto_c5
    invoke-interface {v4, v1, v2}, Lsx1;->setIn1(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_c8

    :pswitch_b9
    check-cast v4, Lsx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lsx1;->setDy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c8

    :pswitch_ba
    check-cast v4, Lsx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lsx1;->setDx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c8

    :pswitch_bb
    check-cast v4, Lsx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lsx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c8

    :pswitch_bc
    check-cast v4, Lsx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lsx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_c8

    :pswitch_bd
    check-cast v4, Lsx1;

    if-nez v3, :cond_10c

    :goto_c6
    move-object/from16 v2, v18

    goto :goto_c7

    :cond_10c
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_c6

    :goto_c7
    invoke-interface {v4, v1, v2}, Lsx1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_c8

    :pswitch_be
    check-cast v4, Lsx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lsx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_c8
    return-void

    :pswitch_bf
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_8

    :goto_c9
    move/from16 v19, v22

    goto :goto_ca

    :sswitch_a9
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10d

    goto :goto_c9

    :cond_10d
    move/from16 v19, v23

    goto :goto_ca

    :sswitch_aa
    const-string v5, "nodes"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_112

    goto :goto_c9

    :sswitch_ab
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10e

    goto :goto_c9

    :cond_10e
    move/from16 v19, v20

    goto :goto_ca

    :sswitch_ac
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10f

    goto :goto_c9

    :cond_10f
    move/from16 v19, v21

    goto :goto_ca

    :sswitch_ad
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_110

    goto :goto_c9

    :cond_110
    move/from16 v19, v24

    goto :goto_ca

    :sswitch_ae
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_111

    goto :goto_c9

    :cond_111
    move/from16 v19, v25

    :cond_112
    :goto_ca
    packed-switch v19, :pswitch_data_9

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_cd

    :pswitch_c0
    check-cast v4, Lrx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lrx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_cd

    :pswitch_c1
    check-cast v4, Lrx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lrx1;->setNodes(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_cd

    :pswitch_c2
    check-cast v4, Lrx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lrx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_cd

    :pswitch_c3
    check-cast v4, Lrx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lrx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_cd

    :pswitch_c4
    check-cast v4, Lrx1;

    if-nez v3, :cond_113

    :goto_cb
    move-object/from16 v2, v18

    goto :goto_cc

    :cond_113
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_cb

    :goto_cc
    invoke-interface {v4, v1, v2}, Lrx1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_cd

    :pswitch_c5
    check-cast v4, Lrx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lrx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_cd
    return-void

    :pswitch_c6
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_9

    :goto_ce
    move/from16 v12, v22

    goto/16 :goto_cf

    :sswitch_af
    const-string v5, "stdDeviationY"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11c

    goto :goto_ce

    :sswitch_b0
    const-string v5, "stdDeviationX"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_114

    goto :goto_ce

    :cond_114
    move/from16 v12, v16

    goto :goto_cf

    :sswitch_b1
    const-string v5, "edgeMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_115

    goto :goto_ce

    :cond_115
    move/from16 v12, v17

    goto :goto_cf

    :sswitch_b2
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_116

    goto :goto_ce

    :cond_116
    move/from16 v12, v23

    goto :goto_cf

    :sswitch_b3
    const-string v5, "in1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_117

    goto :goto_ce

    :cond_117
    move/from16 v12, v19

    goto :goto_cf

    :sswitch_b4
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_118

    goto :goto_ce

    :cond_118
    move/from16 v12, v20

    goto :goto_cf

    :sswitch_b5
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_119

    goto :goto_ce

    :cond_119
    move/from16 v12, v21

    goto :goto_cf

    :sswitch_b6
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11a

    goto :goto_ce

    :cond_11a
    move/from16 v12, v24

    goto :goto_cf

    :sswitch_b7
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11b

    goto :goto_ce

    :cond_11b
    move/from16 v12, v25

    :cond_11c
    :goto_cf
    packed-switch v12, :pswitch_data_a

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_d6

    :pswitch_c7
    check-cast v4, Lqx1;

    if-nez v3, :cond_11d

    const/4 v6, 0x0

    goto :goto_d0

    :cond_11d
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_d0
    invoke-interface {v4, v1, v6}, Lqx1;->setStdDeviationY(Landroid/view/View;F)V

    goto/16 :goto_d6

    :pswitch_c8
    check-cast v4, Lqx1;

    if-nez v3, :cond_11e

    const/4 v6, 0x0

    goto :goto_d1

    :cond_11e
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_d1
    invoke-interface {v4, v1, v6}, Lqx1;->setStdDeviationX(Landroid/view/View;F)V

    goto :goto_d6

    :pswitch_c9
    check-cast v4, Lqx1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lqx1;->setEdgeMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_d6

    :pswitch_ca
    check-cast v4, Lqx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lqx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_d6

    :pswitch_cb
    check-cast v4, Lqx1;

    if-nez v3, :cond_11f

    :goto_d2
    move-object/from16 v2, v18

    goto :goto_d3

    :cond_11f
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_d2

    :goto_d3
    invoke-interface {v4, v1, v2}, Lqx1;->setIn1(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_d6

    :pswitch_cc
    check-cast v4, Lqx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lqx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_d6

    :pswitch_cd
    check-cast v4, Lqx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lqx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_d6

    :pswitch_ce
    check-cast v4, Lqx1;

    if-nez v3, :cond_120

    :goto_d4
    move-object/from16 v2, v18

    goto :goto_d5

    :cond_120
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_d4

    :goto_d5
    invoke-interface {v4, v1, v2}, Lqx1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_d6

    :pswitch_cf
    check-cast v4, Lqx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lqx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_d6
    return-void

    :pswitch_d0
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v8

    sparse-switch v8, :sswitch_data_a

    :goto_d7
    move/from16 v17, v22

    goto :goto_d8

    :sswitch_b8
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_127

    goto :goto_d7

    :sswitch_b9
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_121

    goto :goto_d7

    :cond_121
    move/from16 v17, v23

    goto :goto_d8

    :sswitch_ba
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_122

    goto :goto_d7

    :cond_122
    move/from16 v17, v19

    goto :goto_d8

    :sswitch_bb
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_123

    goto :goto_d7

    :cond_123
    move/from16 v17, v20

    goto :goto_d8

    :sswitch_bc
    const-string v5, "floodOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_124

    goto :goto_d7

    :cond_124
    move/from16 v17, v21

    goto :goto_d8

    :sswitch_bd
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_125

    goto :goto_d7

    :cond_125
    move/from16 v17, v24

    goto :goto_d8

    :sswitch_be
    const-string v5, "floodColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_126

    goto :goto_d7

    :cond_126
    move/from16 v17, v25

    :cond_127
    :goto_d8
    packed-switch v17, :pswitch_data_b

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_dc

    :pswitch_d1
    check-cast v4, Lpx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lpx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_dc

    :pswitch_d2
    check-cast v4, Lpx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lpx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_dc

    :pswitch_d3
    check-cast v4, Lpx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lpx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_dc

    :pswitch_d4
    check-cast v4, Lpx1;

    if-nez v3, :cond_128

    :goto_d9
    move-object/from16 v2, v18

    goto :goto_da

    :cond_128
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_d9

    :goto_da
    invoke-interface {v4, v1, v2}, Lpx1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_dc

    :pswitch_d5
    check-cast v4, Lpx1;

    if-nez v3, :cond_129

    goto :goto_db

    :cond_129
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_db
    invoke-interface {v4, v1, v7}, Lpx1;->setFloodOpacity(Landroid/view/View;F)V

    goto :goto_dc

    :pswitch_d6
    check-cast v4, Lpx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lpx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_dc

    :pswitch_d7
    check-cast v4, Lpx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lpx1;->setFloodColor(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_dc
    return-void

    :pswitch_d8
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_b

    :goto_dd
    move/from16 v8, v22

    goto/16 :goto_de

    :sswitch_bf
    const-string v5, "operator1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_135

    goto :goto_dd

    :sswitch_c0
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12a

    goto :goto_dd

    :cond_12a
    move v8, v10

    goto/16 :goto_de

    :sswitch_c1
    const-string v5, "in2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12b

    goto :goto_dd

    :cond_12b
    move v8, v11

    goto/16 :goto_de

    :sswitch_c2
    const-string v5, "in1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12c

    goto :goto_dd

    :cond_12c
    move v8, v12

    goto/16 :goto_de

    :sswitch_c3
    const-string v5, "k4"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12d

    goto :goto_dd

    :cond_12d
    move/from16 v8, v16

    goto :goto_de

    :sswitch_c4
    const-string v5, "k3"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12e

    goto :goto_dd

    :cond_12e
    move/from16 v8, v17

    goto :goto_de

    :sswitch_c5
    const-string v5, "k2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12f

    goto :goto_dd

    :cond_12f
    move/from16 v8, v23

    goto :goto_de

    :sswitch_c6
    const-string v5, "k1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_130

    goto :goto_dd

    :cond_130
    move/from16 v8, v19

    goto :goto_de

    :sswitch_c7
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_131

    goto :goto_dd

    :cond_131
    move/from16 v8, v20

    goto :goto_de

    :sswitch_c8
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_132

    goto :goto_dd

    :cond_132
    move/from16 v8, v21

    goto :goto_de

    :sswitch_c9
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_133

    goto :goto_dd

    :cond_133
    move/from16 v8, v24

    goto :goto_de

    :sswitch_ca
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_134

    goto/16 :goto_dd

    :cond_134
    move/from16 v8, v25

    :cond_135
    :goto_de
    packed-switch v8, :pswitch_data_c

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_e9

    :pswitch_d9
    check-cast v4, Lox1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lox1;->setOperator1(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e9

    :pswitch_da
    check-cast v4, Lox1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lox1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_e9

    :pswitch_db
    check-cast v4, Lox1;

    if-nez v3, :cond_136

    :goto_df
    move-object/from16 v2, v18

    goto :goto_e0

    :cond_136
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_df

    :goto_e0
    invoke-interface {v4, v1, v2}, Lox1;->setIn2(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e9

    :pswitch_dc
    check-cast v4, Lox1;

    if-nez v3, :cond_137

    :goto_e1
    move-object/from16 v2, v18

    goto :goto_e2

    :cond_137
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_e1

    :goto_e2
    invoke-interface {v4, v1, v2}, Lox1;->setIn1(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e9

    :pswitch_dd
    check-cast v4, Lox1;

    if-nez v3, :cond_138

    const/4 v6, 0x0

    goto :goto_e3

    :cond_138
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_e3
    invoke-interface {v4, v1, v6}, Lox1;->setK4(Landroid/view/View;F)V

    goto/16 :goto_e9

    :pswitch_de
    check-cast v4, Lox1;

    if-nez v3, :cond_139

    const/4 v6, 0x0

    goto :goto_e4

    :cond_139
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_e4
    invoke-interface {v4, v1, v6}, Lox1;->setK3(Landroid/view/View;F)V

    goto :goto_e9

    :pswitch_df
    check-cast v4, Lox1;

    if-nez v3, :cond_13a

    const/4 v6, 0x0

    goto :goto_e5

    :cond_13a
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_e5
    invoke-interface {v4, v1, v6}, Lox1;->setK2(Landroid/view/View;F)V

    goto :goto_e9

    :pswitch_e0
    check-cast v4, Lox1;

    if-nez v3, :cond_13b

    const/4 v6, 0x0

    goto :goto_e6

    :cond_13b
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_e6
    invoke-interface {v4, v1, v6}, Lox1;->setK1(Landroid/view/View;F)V

    goto :goto_e9

    :pswitch_e1
    check-cast v4, Lox1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lox1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_e9

    :pswitch_e2
    check-cast v4, Lox1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lox1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_e9

    :pswitch_e3
    check-cast v4, Lox1;

    if-nez v3, :cond_13c

    :goto_e7
    move-object/from16 v2, v18

    goto :goto_e8

    :cond_13c
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_e7

    :goto_e8
    invoke-interface {v4, v1, v2}, Lox1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_e9

    :pswitch_e4
    check-cast v4, Lox1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lox1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_e9
    return-void

    :pswitch_e5
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_c

    :goto_ea
    move/from16 v16, v22

    goto/16 :goto_eb

    :sswitch_cb
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_144

    goto :goto_ea

    :sswitch_cc
    const-string v5, "type"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13d

    goto :goto_ea

    :cond_13d
    move/from16 v16, v17

    goto :goto_eb

    :sswitch_cd
    const-string v5, "in1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13e

    goto :goto_ea

    :cond_13e
    move/from16 v16, v23

    goto :goto_eb

    :sswitch_ce
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13f

    goto :goto_ea

    :cond_13f
    move/from16 v16, v19

    goto :goto_eb

    :sswitch_cf
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_140

    goto :goto_ea

    :cond_140
    move/from16 v16, v20

    goto :goto_eb

    :sswitch_d0
    const-string v5, "values"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_141

    goto :goto_ea

    :cond_141
    move/from16 v16, v21

    goto :goto_eb

    :sswitch_d1
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_142

    goto :goto_ea

    :cond_142
    move/from16 v16, v24

    goto :goto_eb

    :sswitch_d2
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_143

    goto :goto_ea

    :cond_143
    move/from16 v16, v25

    :cond_144
    :goto_eb
    packed-switch v16, :pswitch_data_d

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_f0

    :pswitch_e6
    check-cast v4, Lnx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lnx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_f0

    :pswitch_e7
    check-cast v4, Lnx1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lnx1;->setType(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f0

    :pswitch_e8
    check-cast v4, Lnx1;

    if-nez v3, :cond_145

    :goto_ec
    move-object/from16 v2, v18

    goto :goto_ed

    :cond_145
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_ec

    :goto_ed
    invoke-interface {v4, v1, v2}, Lnx1;->setIn1(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f0

    :pswitch_e9
    check-cast v4, Lnx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lnx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_f0

    :pswitch_ea
    check-cast v4, Lnx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lnx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_f0

    :pswitch_eb
    check-cast v4, Lnx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lnx1;->setValues(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_f0

    :pswitch_ec
    check-cast v4, Lnx1;

    if-nez v3, :cond_146

    :goto_ee
    move-object/from16 v2, v18

    goto :goto_ef

    :cond_146
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_ee

    :goto_ef
    invoke-interface {v4, v1, v2}, Lnx1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f0

    :pswitch_ed
    check-cast v4, Lnx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lnx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_f0
    return-void

    :pswitch_ee
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_d

    :goto_f1
    move/from16 v16, v22

    goto/16 :goto_f2

    :sswitch_d3
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14e

    goto :goto_f1

    :sswitch_d4
    const-string v5, "mode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_147

    goto :goto_f1

    :cond_147
    move/from16 v16, v17

    goto :goto_f2

    :sswitch_d5
    const-string v5, "in2"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_148

    goto :goto_f1

    :cond_148
    move/from16 v16, v23

    goto :goto_f2

    :sswitch_d6
    const-string v5, "in1"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_149

    goto :goto_f1

    :cond_149
    move/from16 v16, v19

    goto :goto_f2

    :sswitch_d7
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14a

    goto :goto_f1

    :cond_14a
    move/from16 v16, v20

    goto :goto_f2

    :sswitch_d8
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14b

    goto :goto_f1

    :cond_14b
    move/from16 v16, v21

    goto :goto_f2

    :sswitch_d9
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14c

    goto :goto_f1

    :cond_14c
    move/from16 v16, v24

    goto :goto_f2

    :sswitch_da
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14d

    goto :goto_f1

    :cond_14d
    move/from16 v16, v25

    :cond_14e
    :goto_f2
    packed-switch v16, :pswitch_data_e

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_f9

    :pswitch_ef
    check-cast v4, Lmx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lmx1;->setWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_f9

    :pswitch_f0
    check-cast v4, Lmx1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lmx1;->setMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f9

    :pswitch_f1
    check-cast v4, Lmx1;

    if-nez v3, :cond_14f

    :goto_f3
    move-object/from16 v2, v18

    goto :goto_f4

    :cond_14f
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_f3

    :goto_f4
    invoke-interface {v4, v1, v2}, Lmx1;->setIn2(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f9

    :pswitch_f2
    check-cast v4, Lmx1;

    if-nez v3, :cond_150

    :goto_f5
    move-object/from16 v2, v18

    goto :goto_f6

    :cond_150
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_f5

    :goto_f6
    invoke-interface {v4, v1, v2}, Lmx1;->setIn1(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f9

    :pswitch_f3
    check-cast v4, Lmx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lmx1;->setY(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_f9

    :pswitch_f4
    check-cast v4, Lmx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lmx1;->setX(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_f9

    :pswitch_f5
    check-cast v4, Lmx1;

    if-nez v3, :cond_151

    :goto_f7
    move-object/from16 v2, v18

    goto :goto_f8

    :cond_151
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_f7

    :goto_f8
    invoke-interface {v4, v1, v2}, Lmx1;->setResult(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f9

    :pswitch_f6
    check-cast v4, Lmx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Lmx1;->setHeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    :goto_f9
    return-void

    :pswitch_f7
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_e

    :goto_fa
    move/from16 v8, v22

    goto/16 :goto_fb

    :sswitch_db
    const-string v5, "strokeWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_152

    goto :goto_fa

    :cond_152
    const/16 v8, 0x1e

    goto/16 :goto_fb

    :sswitch_dc
    const-string v5, "responsible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_153

    goto :goto_fa

    :cond_153
    const/16 v8, 0x1d

    goto/16 :goto_fb

    :sswitch_dd
    const-string v5, "strokeLinejoin"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_154

    goto :goto_fa

    :cond_154
    const/16 v8, 0x1c

    goto/16 :goto_fb

    :sswitch_de
    const-string v5, "display"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_155

    goto :goto_fa

    :cond_155
    const/16 v8, 0x1b

    goto/16 :goto_fb

    :sswitch_df
    const-string v5, "strokeLinecap"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_156

    goto :goto_fa

    :cond_156
    const/16 v8, 0x1a

    goto/16 :goto_fb

    :sswitch_e0
    const-string v5, "clipRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_157

    goto :goto_fa

    :cond_157
    const/16 v8, 0x19

    goto/16 :goto_fb

    :sswitch_e1
    const-string v5, "clipPath"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_158

    goto :goto_fa

    :cond_158
    const/16 v8, 0x18

    goto/16 :goto_fb

    :sswitch_e2
    const-string v5, "strokeDasharray"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_159

    goto :goto_fa

    :cond_159
    const/16 v8, 0x17

    goto/16 :goto_fb

    :sswitch_e3
    const-string v5, "markerStart"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15a

    goto :goto_fa

    :cond_15a
    const/16 v8, 0x16

    goto/16 :goto_fb

    :sswitch_e4
    const-string v5, "vectorEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15b

    goto/16 :goto_fa

    :cond_15b
    const/16 v8, 0x15

    goto/16 :goto_fb

    :sswitch_e5
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15c

    goto/16 :goto_fa

    :cond_15c
    const/16 v8, 0x14

    goto/16 :goto_fb

    :sswitch_e6
    const-string v5, "strokeMiterlimit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15d

    goto/16 :goto_fa

    :cond_15d
    const/16 v8, 0x13

    goto/16 :goto_fb

    :sswitch_e7
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15e

    goto/16 :goto_fa

    :cond_15e
    const/16 v8, 0x12

    goto/16 :goto_fb

    :sswitch_e8
    const-string v5, "mask"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15f

    goto/16 :goto_fa

    :cond_15f
    const/16 v8, 0x11

    goto/16 :goto_fb

    :sswitch_e9
    const-string v5, "fill"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_160

    goto/16 :goto_fa

    :cond_160
    const/16 v8, 0x10

    goto/16 :goto_fb

    :sswitch_ea
    const-string v5, "ry"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_161

    goto/16 :goto_fa

    :cond_161
    const/16 v8, 0xf

    goto/16 :goto_fb

    :sswitch_eb
    const-string v5, "rx"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_162

    goto/16 :goto_fa

    :cond_162
    const/16 v8, 0xe

    goto/16 :goto_fb

    :sswitch_ec
    const-string v5, "cy"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_163

    goto/16 :goto_fa

    :cond_163
    const/16 v8, 0xd

    goto/16 :goto_fb

    :sswitch_ed
    const-string v5, "cx"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_164

    goto/16 :goto_fa

    :cond_164
    const/16 v8, 0xc

    goto/16 :goto_fb

    :sswitch_ee
    const-string v5, "strokeDashoffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_170

    goto/16 :goto_fa

    :sswitch_ef
    const-string v5, "fillOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_165

    goto/16 :goto_fa

    :cond_165
    move v8, v10

    goto/16 :goto_fb

    :sswitch_f0
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_166

    goto/16 :goto_fa

    :cond_166
    move v8, v11

    goto/16 :goto_fb

    :sswitch_f1
    const-string v5, "strokeOpacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_167

    goto/16 :goto_fa

    :cond_167
    move v8, v12

    goto/16 :goto_fb

    :sswitch_f2
    const-string v5, "fillRule"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_168

    goto/16 :goto_fa

    :cond_168
    move/from16 v8, v16

    goto :goto_fb

    :sswitch_f3
    const-string v5, "stroke"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_169

    goto/16 :goto_fa

    :cond_169
    move/from16 v8, v17

    goto :goto_fb

    :sswitch_f4
    const-string v5, "markerMid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16a

    goto/16 :goto_fa

    :cond_16a
    move/from16 v8, v23

    goto :goto_fb

    :sswitch_f5
    const-string v5, "markerEnd"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16b

    goto/16 :goto_fa

    :cond_16b
    move/from16 v8, v19

    goto :goto_fb

    :sswitch_f6
    const-string v5, "propList"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16c

    goto/16 :goto_fa

    :cond_16c
    move/from16 v8, v20

    goto :goto_fb

    :sswitch_f7
    const-string v5, "matrix"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16d

    goto/16 :goto_fa

    :cond_16d
    move/from16 v8, v21

    goto :goto_fb

    :sswitch_f8
    const-string v5, "opacity"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16e

    goto/16 :goto_fa

    :cond_16e
    move/from16 v8, v24

    goto :goto_fb

    :sswitch_f9
    const-string v5, "filter"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16f

    goto/16 :goto_fa

    :cond_16f
    move/from16 v8, v25

    :cond_170
    :goto_fb
    packed-switch v8, :pswitch_data_f

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_11f

    :pswitch_f8
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_f9
    check-cast v4, Llx1;

    if-nez v3, :cond_171

    :goto_fc
    move/from16 v2, v25

    goto :goto_fd

    :cond_171
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    goto :goto_fc

    :goto_fd
    invoke-interface {v4, v1, v2}, Llx1;->setResponsible(Landroid/view/View;Z)V

    goto/16 :goto_11f

    :pswitch_fa
    check-cast v4, Llx1;

    if-nez v3, :cond_172

    :goto_fe
    move/from16 v2, v25

    goto :goto_ff

    :cond_172
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_fe

    :goto_ff
    invoke-interface {v4, v1, v2}, Llx1;->setStrokeLinejoin(Landroid/view/View;I)V

    goto/16 :goto_11f

    :pswitch_fb
    check-cast v4, Llx1;

    if-nez v3, :cond_173

    :goto_100
    move-object/from16 v2, v18

    goto :goto_101

    :cond_173
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_100

    :goto_101
    invoke-interface {v4, v1, v2}, Llx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_11f

    :pswitch_fc
    check-cast v4, Llx1;

    if-nez v3, :cond_174

    :goto_102
    move/from16 v2, v25

    goto :goto_103

    :cond_174
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_102

    :goto_103
    invoke-interface {v4, v1, v2}, Llx1;->setStrokeLinecap(Landroid/view/View;I)V

    goto/16 :goto_11f

    :pswitch_fd
    check-cast v4, Llx1;

    if-nez v3, :cond_175

    :goto_104
    move/from16 v2, v25

    goto :goto_105

    :cond_175
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_104

    :goto_105
    invoke-interface {v4, v1, v2}, Llx1;->setClipRule(Landroid/view/View;I)V

    goto/16 :goto_11f

    :pswitch_fe
    check-cast v4, Llx1;

    if-nez v3, :cond_176

    :goto_106
    move-object/from16 v2, v18

    goto :goto_107

    :cond_176
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_106

    :goto_107
    invoke-interface {v4, v1, v2}, Llx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_11f

    :pswitch_ff
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_100
    check-cast v4, Llx1;

    if-nez v3, :cond_177

    :goto_108
    move-object/from16 v2, v18

    goto :goto_109

    :cond_177
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_108

    :goto_109
    invoke-interface {v4, v1, v2}, Llx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_11f

    :pswitch_101
    check-cast v4, Llx1;

    if-nez v3, :cond_178

    :goto_10a
    move/from16 v2, v25

    goto :goto_10b

    :cond_178
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_10a

    :goto_10b
    invoke-interface {v4, v1, v2}, Llx1;->setVectorEffect(Landroid/view/View;I)V

    goto/16 :goto_11f

    :pswitch_102
    check-cast v4, Llx1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Llx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_11f

    :pswitch_103
    check-cast v4, Llx1;

    if-nez v3, :cond_179

    const/4 v6, 0x0

    goto :goto_10c

    :cond_179
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_10c
    invoke-interface {v4, v1, v6}, Llx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    goto/16 :goto_11f

    :pswitch_104
    check-cast v4, Llx1;

    if-nez v3, :cond_17a

    :goto_10d
    move-object/from16 v2, v18

    goto :goto_10e

    :cond_17a
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_10d

    :goto_10e
    invoke-interface {v4, v1, v2}, Llx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_11f

    :pswitch_105
    check-cast v4, Llx1;

    if-nez v3, :cond_17b

    :goto_10f
    move-object/from16 v2, v18

    goto :goto_110

    :cond_17b
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_10f

    :goto_110
    invoke-interface {v4, v1, v2}, Llx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_11f

    :pswitch_106
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_107
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setRy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_108
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setRx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_109
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setCy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_10a
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setCx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto/16 :goto_11f

    :pswitch_10b
    check-cast v4, Llx1;

    if-nez v3, :cond_17c

    const/4 v6, 0x0

    goto :goto_111

    :cond_17c
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_111
    invoke-interface {v4, v1, v6}, Llx1;->setStrokeDashoffset(Landroid/view/View;F)V

    goto/16 :goto_11f

    :pswitch_10c
    check-cast v4, Llx1;

    if-nez v3, :cond_17d

    goto :goto_112

    :cond_17d
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_112
    invoke-interface {v4, v1, v7}, Llx1;->setFillOpacity(Landroid/view/View;F)V

    goto/16 :goto_11f

    :pswitch_10d
    check-cast v4, Llx1;

    if-nez v3, :cond_17e

    :goto_113
    move-object/from16 v2, v18

    goto :goto_114

    :cond_17e
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_113

    :goto_114
    invoke-interface {v4, v1, v2}, Llx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_11f

    :pswitch_10e
    check-cast v4, Llx1;

    if-nez v3, :cond_17f

    goto :goto_115

    :cond_17f
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_115
    invoke-interface {v4, v1, v7}, Llx1;->setStrokeOpacity(Landroid/view/View;F)V

    goto/16 :goto_11f

    :pswitch_10f
    check-cast v4, Llx1;

    if-nez v3, :cond_180

    :goto_116
    move/from16 v2, v24

    goto :goto_117

    :cond_180
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v24

    goto :goto_116

    :goto_117
    invoke-interface {v4, v1, v2}, Llx1;->setFillRule(Landroid/view/View;I)V

    goto :goto_11f

    :pswitch_110
    check-cast v4, Llx1;

    new-instance v2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {v2, v3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v4, v1, v2}, Llx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    goto :goto_11f

    :pswitch_111
    check-cast v4, Llx1;

    if-nez v3, :cond_181

    :goto_118
    move-object/from16 v2, v18

    goto :goto_119

    :cond_181
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_118

    :goto_119
    invoke-interface {v4, v1, v2}, Llx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_11f

    :pswitch_112
    check-cast v4, Llx1;

    if-nez v3, :cond_182

    :goto_11a
    move-object/from16 v2, v18

    goto :goto_11b

    :cond_182
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_11a

    :goto_11b
    invoke-interface {v4, v1, v2}, Llx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_11f

    :pswitch_113
    check-cast v4, Llx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Llx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_11f

    :pswitch_114
    check-cast v4, Llx1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Llx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_11f

    :pswitch_115
    if-nez v3, :cond_183

    goto :goto_11c

    :cond_183
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v7

    :goto_11c
    invoke-virtual {v4, v1, v7}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    goto :goto_11f

    :pswitch_116
    check-cast v4, Llx1;

    if-nez v3, :cond_184

    :goto_11d
    move-object/from16 v2, v18

    goto :goto_11e

    :cond_184
    move-object/from16 v18, v3

    check-cast v18, Ljava/lang/String;

    goto :goto_11d

    :goto_11e
    invoke-interface {v4, v1, v2}, Llx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    :goto_11f
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f7
        :pswitch_ee
        :pswitch_e5
        :pswitch_d8
        :pswitch_d0
        :pswitch_c6
        :pswitch_bf
        :pswitch_b6
        :pswitch_ae
        :pswitch_8b
        :pswitch_6c
        :pswitch_49
        :pswitch_29
        :pswitch_15
        :pswitch_14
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
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x76d93c6b -> :sswitch_5
        -0x7174bc61 -> :sswitch_4
        -0x54538c14 -> :sswitch_3
        -0x395ff881 -> :sswitch_2
        -0x1c9657bf -> :sswitch_1
        0xad8e30b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x732b91e1 -> :sswitch_18
        -0x4b8807f5 -> :sswitch_17
        -0x4072683f -> :sswitch_16
        -0x37a9a5bf -> :sswitch_15
        -0x37a98852 -> :sswitch_14
        -0x117e564a -> :sswitch_13
        0xeb9 -> :sswitch_12
        0xeba -> :sswitch_11
        0xed8 -> :sswitch_10
        0xed9 -> :sswitch_f
        0x3306ec -> :sswitch_e
        0x337a8b -> :sswitch_d
        0x557f730 -> :sswitch_c
        0xcf0d448 -> :sswitch_b
        0x36b25395 -> :sswitch_a
        0x36b3866c -> :sswitch_9
        0x63a518c2 -> :sswitch_8
        0x6ca3aa1c -> :sswitch_7
        0x6e2146f6 -> :sswitch_6
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x4bf73488 -> :sswitch_37
        -0x4b8807f5 -> :sswitch_36
        -0x4072683f -> :sswitch_35
        -0x3b3da15f -> :sswitch_34
        -0x37a9a5bf -> :sswitch_33
        -0x37a98852 -> :sswitch_32
        -0x352a89c8 -> :sswitch_31
        -0x2b7578e1 -> :sswitch_30
        -0x18d3d54d -> :sswitch_2f
        -0x117e564a -> :sswitch_2e
        -0x3330ef8 -> :sswitch_2d
        -0x2a83503 -> :sswitch_2c
        0xeb9 -> :sswitch_2b
        0xeba -> :sswitch_2a
        0xed8 -> :sswitch_29
        0xed9 -> :sswitch_28
        0x2ff583 -> :sswitch_27
        0x3306ec -> :sswitch_26
        0x337a8b -> :sswitch_25
        0x4b3162e -> :sswitch_24
        0x5a72f63 -> :sswitch_23
        0x63a48b4 -> :sswitch_22
        0xcf0d448 -> :sswitch_21
        0x17f096af -> :sswitch_20
        0x36b25395 -> :sswitch_1f
        0x36b3866c -> :sswitch_1e
        0x3d3f8e06 -> :sswitch_1d
        0x63a518c2 -> :sswitch_1c
        0x6ab59576 -> :sswitch_1b
        0x6e2146f6 -> :sswitch_1a
        0x72aeea6e -> :sswitch_19
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
    .end packed-switch

    :sswitch_data_3
    .sparse-switch
        -0x4bf73488 -> :sswitch_59
        -0x4b8807f5 -> :sswitch_58
        -0x48c76ed9 -> :sswitch_57
        -0x4072683f -> :sswitch_56
        -0x3b3da15f -> :sswitch_55
        -0x37a9a5bf -> :sswitch_54
        -0x37a98852 -> :sswitch_53
        -0x352a89c8 -> :sswitch_52
        -0x2b7578e1 -> :sswitch_51
        -0x18d3d54d -> :sswitch_50
        -0x117e564a -> :sswitch_4f
        -0x3330ef8 -> :sswitch_4e
        -0x2a83503 -> :sswitch_4d
        0x78 -> :sswitch_4c
        0x79 -> :sswitch_4b
        0x1bde4 -> :sswitch_4a
        0x2ff583 -> :sswitch_49
        0x3306ec -> :sswitch_48
        0x337a8b -> :sswitch_47
        0x4b3162e -> :sswitch_46
        0x5899705 -> :sswitch_45
        0x5a72f63 -> :sswitch_44
        0x63a48b4 -> :sswitch_43
        0x6be2dc6 -> :sswitch_42
        0xcf0d448 -> :sswitch_41
        0x17f096af -> :sswitch_40
        0x36b25395 -> :sswitch_3f
        0x36b3866c -> :sswitch_3e
        0x3d3f8e06 -> :sswitch_3d
        0x63a518c2 -> :sswitch_3c
        0x6ab59576 -> :sswitch_3b
        0x6e2146f6 -> :sswitch_3a
        0x71baeb28 -> :sswitch_39
        0x72aeea6e -> :sswitch_38
    .end sparse-switch

    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
    .end packed-switch

    :sswitch_data_4
    .sparse-switch
        -0x4bf73488 -> :sswitch_77
        -0x4b8807f5 -> :sswitch_76
        -0x4072683f -> :sswitch_75
        -0x3b3da15f -> :sswitch_74
        -0x37a9a5bf -> :sswitch_73
        -0x37a98852 -> :sswitch_72
        -0x352a89c8 -> :sswitch_71
        -0x2bc67c59 -> :sswitch_70
        -0x2b7578e1 -> :sswitch_6f
        -0x18d3d54d -> :sswitch_6e
        -0x117e564a -> :sswitch_6d
        -0x3330ef8 -> :sswitch_6c
        -0x2a83503 -> :sswitch_6b
        0x2ff583 -> :sswitch_6a
        0x300c4f -> :sswitch_69
        0x3306ec -> :sswitch_68
        0x337a8b -> :sswitch_67
        0x4b3162e -> :sswitch_66
        0x5a72f63 -> :sswitch_65
        0x63a48b4 -> :sswitch_64
        0xcf0d448 -> :sswitch_63
        0x15caa0f0 -> :sswitch_62
        0x17f096af -> :sswitch_61
        0x36b25395 -> :sswitch_60
        0x36b3866c -> :sswitch_5f
        0x3d3f8e06 -> :sswitch_5e
        0x63a518c2 -> :sswitch_5d
        0x6ab59576 -> :sswitch_5c
        0x6e2146f6 -> :sswitch_5b
        0x72aeea6e -> :sswitch_5a
    .end sparse-switch

    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_8a
        :pswitch_89
        :pswitch_88
        :pswitch_87
        :pswitch_86
        :pswitch_85
        :pswitch_84
        :pswitch_83
        :pswitch_82
        :pswitch_81
        :pswitch_80
        :pswitch_7f
        :pswitch_7e
        :pswitch_7d
        :pswitch_7c
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
        :pswitch_78
        :pswitch_77
        :pswitch_76
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
    .end packed-switch

    :sswitch_data_5
    .sparse-switch
        -0x4bf73488 -> :sswitch_99
        -0x4b8807f5 -> :sswitch_98
        -0x48c76ed9 -> :sswitch_97
        -0x4072683f -> :sswitch_96
        -0x3b3da15f -> :sswitch_95
        -0x37a9a5bf -> :sswitch_94
        -0x37a98852 -> :sswitch_93
        -0x352a89c8 -> :sswitch_92
        -0x2bc67c59 -> :sswitch_91
        -0x2b7578e1 -> :sswitch_90
        -0x18d3d54d -> :sswitch_8f
        -0x117e564a -> :sswitch_8e
        -0x3330ef8 -> :sswitch_8d
        -0x2a83503 -> :sswitch_8c
        0x78 -> :sswitch_8b
        0x79 -> :sswitch_8a
        0x2ff583 -> :sswitch_89
        0x300c4f -> :sswitch_88
        0x3306ec -> :sswitch_87
        0x337a8b -> :sswitch_86
        0x4b3162e -> :sswitch_85
        0x5a72f63 -> :sswitch_84
        0x63a48b4 -> :sswitch_83
        0x6be2dc6 -> :sswitch_82
        0xcf0d448 -> :sswitch_81
        0x15caa0f0 -> :sswitch_80
        0x17f096af -> :sswitch_7f
        0x36b25395 -> :sswitch_7e
        0x36b3866c -> :sswitch_7d
        0x3d3f8e06 -> :sswitch_7c
        0x63a518c2 -> :sswitch_7b
        0x6ab59576 -> :sswitch_7a
        0x6e2146f6 -> :sswitch_79
        0x72aeea6e -> :sswitch_78
    .end sparse-switch

    :pswitch_data_6
    .packed-switch 0x0
        :pswitch_ad
        :pswitch_ac
        :pswitch_ab
        :pswitch_aa
        :pswitch_a9
        :pswitch_a8
        :pswitch_a7
        :pswitch_a6
        :pswitch_a5
        :pswitch_a4
        :pswitch_a3
        :pswitch_a2
        :pswitch_a1
        :pswitch_a0
        :pswitch_9f
        :pswitch_9e
        :pswitch_9d
        :pswitch_9c
        :pswitch_9b
        :pswitch_9a
        :pswitch_99
        :pswitch_98
        :pswitch_97
        :pswitch_96
        :pswitch_95
        :pswitch_94
        :pswitch_93
        :pswitch_92
        :pswitch_91
        :pswitch_90
        :pswitch_8f
        :pswitch_8e
        :pswitch_8d
        :pswitch_8c
    .end packed-switch

    :sswitch_data_6
    .sparse-switch
        -0x5b8aad38 -> :sswitch_a0
        -0x48c76ed9 -> :sswitch_9f
        -0x359af929 -> :sswitch_9e
        0x78 -> :sswitch_9d
        0x79 -> :sswitch_9c
        0x337a8b -> :sswitch_9b
        0x6be2dc6 -> :sswitch_9a
    .end sparse-switch

    :pswitch_data_7
    .packed-switch 0x0
        :pswitch_b5
        :pswitch_b4
        :pswitch_b3
        :pswitch_b2
        :pswitch_b1
        :pswitch_b0
        :pswitch_af
    .end packed-switch

    :sswitch_data_7
    .sparse-switch
        -0x48c76ed9 -> :sswitch_a8
        -0x37b237e3 -> :sswitch_a7
        0x78 -> :sswitch_a6
        0x79 -> :sswitch_a5
        0xc94 -> :sswitch_a4
        0xc95 -> :sswitch_a3
        0x197ac -> :sswitch_a2
        0x6be2dc6 -> :sswitch_a1
    .end sparse-switch

    :pswitch_data_8
    .packed-switch 0x0
        :pswitch_be
        :pswitch_bd
        :pswitch_bc
        :pswitch_bb
        :pswitch_ba
        :pswitch_b9
        :pswitch_b8
        :pswitch_b7
    .end packed-switch

    :sswitch_data_8
    .sparse-switch
        -0x48c76ed9 -> :sswitch_ae
        -0x37b237e3 -> :sswitch_ad
        0x78 -> :sswitch_ac
        0x79 -> :sswitch_ab
        0x64212b1 -> :sswitch_aa
        0x6be2dc6 -> :sswitch_a9
    .end sparse-switch

    :pswitch_data_9
    .packed-switch 0x0
        :pswitch_c5
        :pswitch_c4
        :pswitch_c3
        :pswitch_c2
        :pswitch_c1
        :pswitch_c0
    .end packed-switch

    :sswitch_data_9
    .sparse-switch
        -0x48c76ed9 -> :sswitch_b7
        -0x37b237e3 -> :sswitch_b6
        0x78 -> :sswitch_b5
        0x79 -> :sswitch_b4
        0x197ac -> :sswitch_b3
        0x6be2dc6 -> :sswitch_b2
        0x5b3cf500 -> :sswitch_b1
        0x6d85a67a -> :sswitch_b0
        0x6d85a67b -> :sswitch_af
    .end sparse-switch

    :pswitch_data_a
    .packed-switch 0x0
        :pswitch_cf
        :pswitch_ce
        :pswitch_cd
        :pswitch_cc
        :pswitch_cb
        :pswitch_ca
        :pswitch_c9
        :pswitch_c8
        :pswitch_c7
    .end packed-switch

    :sswitch_data_a
    .sparse-switch
        -0x74df15fb -> :sswitch_be
        -0x48c76ed9 -> :sswitch_bd
        -0x3d926dd3 -> :sswitch_bc
        -0x37b237e3 -> :sswitch_bb
        0x78 -> :sswitch_ba
        0x79 -> :sswitch_b9
        0x6be2dc6 -> :sswitch_b8
    .end sparse-switch

    :pswitch_data_b
    .packed-switch 0x0
        :pswitch_d7
        :pswitch_d6
        :pswitch_d5
        :pswitch_d4
        :pswitch_d3
        :pswitch_d2
        :pswitch_d1
    .end packed-switch

    :sswitch_data_b
    .sparse-switch
        -0x48c76ed9 -> :sswitch_ca
        -0x37b237e3 -> :sswitch_c9
        0x78 -> :sswitch_c8
        0x79 -> :sswitch_c7
        0xd26 -> :sswitch_c6
        0xd27 -> :sswitch_c5
        0xd28 -> :sswitch_c4
        0xd29 -> :sswitch_c3
        0x197ac -> :sswitch_c2
        0x197ad -> :sswitch_c1
        0x6be2dc6 -> :sswitch_c0
        0x631aec0d -> :sswitch_bf
    .end sparse-switch

    :pswitch_data_c
    .packed-switch 0x0
        :pswitch_e4
        :pswitch_e3
        :pswitch_e2
        :pswitch_e1
        :pswitch_e0
        :pswitch_df
        :pswitch_de
        :pswitch_dd
        :pswitch_dc
        :pswitch_db
        :pswitch_da
        :pswitch_d9
    .end packed-switch

    :sswitch_data_c
    .sparse-switch
        -0x48c76ed9 -> :sswitch_d2
        -0x37b237e3 -> :sswitch_d1
        -0x311a62de -> :sswitch_d0
        0x78 -> :sswitch_cf
        0x79 -> :sswitch_ce
        0x197ac -> :sswitch_cd
        0x368f3a -> :sswitch_cc
        0x6be2dc6 -> :sswitch_cb
    .end sparse-switch

    :pswitch_data_d
    .packed-switch 0x0
        :pswitch_ed
        :pswitch_ec
        :pswitch_eb
        :pswitch_ea
        :pswitch_e9
        :pswitch_e8
        :pswitch_e7
        :pswitch_e6
    .end packed-switch

    :sswitch_data_d
    .sparse-switch
        -0x48c76ed9 -> :sswitch_da
        -0x37b237e3 -> :sswitch_d9
        0x78 -> :sswitch_d8
        0x79 -> :sswitch_d7
        0x197ac -> :sswitch_d6
        0x197ad -> :sswitch_d5
        0x3339a3 -> :sswitch_d4
        0x6be2dc6 -> :sswitch_d3
    .end sparse-switch

    :pswitch_data_e
    .packed-switch 0x0
        :pswitch_f6
        :pswitch_f5
        :pswitch_f4
        :pswitch_f3
        :pswitch_f2
        :pswitch_f1
        :pswitch_f0
        :pswitch_ef
    .end packed-switch

    :sswitch_data_e
    .sparse-switch
        -0x4bf73488 -> :sswitch_f9
        -0x4b8807f5 -> :sswitch_f8
        -0x4072683f -> :sswitch_f7
        -0x3b3da15f -> :sswitch_f6
        -0x37a9a5bf -> :sswitch_f5
        -0x37a98852 -> :sswitch_f4
        -0x352a89c8 -> :sswitch_f3
        -0x2b7578e1 -> :sswitch_f2
        -0x18d3d54d -> :sswitch_f1
        -0x117e564a -> :sswitch_f0
        -0x3330ef8 -> :sswitch_ef
        -0x2a83503 -> :sswitch_ee
        0xc75 -> :sswitch_ed
        0xc76 -> :sswitch_ec
        0xe46 -> :sswitch_eb
        0xe47 -> :sswitch_ea
        0x2ff583 -> :sswitch_e9
        0x3306ec -> :sswitch_e8
        0x337a8b -> :sswitch_e7
        0x4b3162e -> :sswitch_e6
        0x5a72f63 -> :sswitch_e5
        0x63a48b4 -> :sswitch_e4
        0xcf0d448 -> :sswitch_e3
        0x17f096af -> :sswitch_e2
        0x36b25395 -> :sswitch_e1
        0x36b3866c -> :sswitch_e0
        0x3d3f8e06 -> :sswitch_df
        0x63a518c2 -> :sswitch_de
        0x6ab59576 -> :sswitch_dd
        0x6e2146f6 -> :sswitch_dc
        0x72aeea6e -> :sswitch_db
    .end sparse-switch

    :pswitch_data_f
    .packed-switch 0x0
        :pswitch_116
        :pswitch_115
        :pswitch_114
        :pswitch_113
        :pswitch_112
        :pswitch_111
        :pswitch_110
        :pswitch_10f
        :pswitch_10e
        :pswitch_10d
        :pswitch_10c
        :pswitch_10b
        :pswitch_10a
        :pswitch_109
        :pswitch_108
        :pswitch_107
        :pswitch_106
        :pswitch_105
        :pswitch_104
        :pswitch_103
        :pswitch_102
        :pswitch_101
        :pswitch_100
        :pswitch_ff
        :pswitch_fe
        :pswitch_fd
        :pswitch_fc
        :pswitch_fb
        :pswitch_fa
        :pswitch_f9
        :pswitch_f8
    .end packed-switch
.end method

.method public Y(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    iget v0, p0, Lkx1;->c:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->Y(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "setNativeValue"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p0, LA;->b:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/react/uimanager/BaseViewManager;

    check-cast p2, LBA1;

    const/4 v0, 0x0

    invoke-interface {p3, v0}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p3

    invoke-interface {p2, p1, p3}, LBA1;->setNativeValue(Landroid/view/View;Z)V

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x1a
        :pswitch_0
    .end packed-switch
.end method
