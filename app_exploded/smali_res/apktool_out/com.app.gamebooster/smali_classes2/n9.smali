.class public final Ln9;
.super LA;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V
    .locals 0

    iput p2, p0, Ln9;->c:I

    invoke-direct {p0, p1}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    return-void
.end method

.method private final F0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 5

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
    const-string v1, "topInsetEnabled"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x1f

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "largeTitle"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x1e

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "largeTitleHideShadow"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "titleFontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "backTitle"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "backgroundColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "headerLeftBarButtonItems"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "hideBackButton"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "headerRightBarButtonItems"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "largeTitleFontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "hideShadow"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "backTitleFontFamily"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "backTitleFontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "title"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "largeTitleFontFamily"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "backButtonInCustomView"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "largeTitleBackgroundColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "direction"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "backTitleVisible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "backButtonDisplayMode"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "largeTitleFontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "hidden"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto/16 :goto_0

    :cond_16
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_17
    const-string v1, "titleFontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto/16 :goto_0

    :cond_17
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_18
    const-string v1, "disableBackButtonMenu"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_0

    :cond_18
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_19
    const-string v1, "titleFontFamily"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_1a
    const-string v1, "largeTitleColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_1b
    const-string v1, "blurEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_0

    :cond_1b
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1c
    const-string v1, "titleColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_0

    :cond_1c
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1d
    const-string v1, "translucent"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1e
    const-string v1, "userInterfaceStyle"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    goto :goto_0

    :cond_1e
    move v4, v2

    goto :goto_0

    :sswitch_1f
    const-string v1, "synchronousShadowStateUpdatesEnabled"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_0

    :cond_1f
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Lax1;

    if-nez p3, :cond_20

    goto :goto_1

    :cond_20
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, Lax1;->setTopInsetEnabled(Landroid/view/View;Z)V

    return-void

    :pswitch_1
    check-cast v0, Lax1;

    if-nez p3, :cond_21

    goto :goto_2

    :cond_21
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, Lax1;->setLargeTitle(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, Lax1;

    if-nez p3, :cond_22

    goto :goto_3

    :cond_22
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_3
    invoke-interface {v0, p1, v3}, Lax1;->setLargeTitleHideShadow(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, Lax1;

    if-nez p3, :cond_23

    goto :goto_4

    :cond_23
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, Lax1;->setTitleFontSize(Landroid/view/View;I)V

    return-void

    :pswitch_4
    check-cast v0, Lax1;

    if-nez p3, :cond_24

    goto :goto_5

    :cond_24
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_5
    invoke-interface {v0, p1, v1}, Lax1;->setBackTitle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v0, Lax1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lax1;->setBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_6
    check-cast v0, Lax1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lax1;->setHeaderLeftBarButtonItems(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_7
    check-cast v0, Lax1;

    if-nez p3, :cond_25

    goto :goto_6

    :cond_25
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, Lax1;->setHideBackButton(Landroid/view/View;Z)V

    return-void

    :pswitch_8
    check-cast v0, Lax1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lax1;->setHeaderRightBarButtonItems(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_9
    check-cast v0, Lax1;

    if-nez p3, :cond_26

    goto :goto_7

    :cond_26
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v1}, Lax1;->setLargeTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_a
    check-cast v0, Lax1;

    if-nez p3, :cond_27

    goto :goto_8

    :cond_27
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, Lax1;->setHideShadow(Landroid/view/View;Z)V

    return-void

    :pswitch_b
    check-cast v0, Lax1;

    if-nez p3, :cond_28

    goto :goto_9

    :cond_28
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v1}, Lax1;->setBackTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_c
    check-cast v0, Lax1;

    if-nez p3, :cond_29

    goto :goto_a

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_a
    invoke-interface {v0, p1, v3}, Lax1;->setBackTitleFontSize(Landroid/view/View;I)V

    return-void

    :pswitch_d
    check-cast v0, Lax1;

    if-nez p3, :cond_2a

    goto :goto_b

    :cond_2a
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v1}, Lax1;->setTitle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, Lax1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lax1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_f
    check-cast v0, Lax1;

    if-nez p3, :cond_2b

    goto :goto_c

    :cond_2b
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_c
    invoke-interface {v0, p1, v1}, Lax1;->setLargeTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_10
    check-cast v0, Lax1;

    if-nez p3, :cond_2c

    goto :goto_d

    :cond_2c
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_d
    invoke-interface {v0, p1, v3}, Lax1;->setBackButtonInCustomView(Landroid/view/View;Z)V

    return-void

    :pswitch_11
    check-cast v0, Lax1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lax1;->setLargeTitleBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_12
    check-cast v0, Lax1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lax1;->setDirection(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_13
    check-cast v0, Lax1;

    if-nez p3, :cond_2d

    goto :goto_e

    :cond_2d
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_e
    invoke-interface {v0, p1, v2}, Lax1;->setBackTitleVisible(Landroid/view/View;Z)V

    return-void

    :pswitch_14
    check-cast v0, Lax1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lax1;->setBackButtonDisplayMode(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_15
    check-cast v0, Lax1;

    if-nez p3, :cond_2e

    goto :goto_f

    :cond_2e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_f
    invoke-interface {v0, p1, v3}, Lax1;->setLargeTitleFontSize(Landroid/view/View;I)V

    return-void

    :pswitch_16
    check-cast v0, Lax1;

    if-nez p3, :cond_2f

    goto :goto_10

    :cond_2f
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_10
    invoke-interface {v0, p1, v3}, Lax1;->setHidden(Landroid/view/View;Z)V

    return-void

    :pswitch_17
    check-cast v0, Lax1;

    if-nez p3, :cond_30

    goto :goto_11

    :cond_30
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v1}, Lax1;->setTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_18
    check-cast v0, Lax1;

    if-nez p3, :cond_31

    goto :goto_12

    :cond_31
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_12
    invoke-interface {v0, p1, v3}, Lax1;->setDisableBackButtonMenu(Landroid/view/View;Z)V

    return-void

    :pswitch_19
    check-cast v0, Lax1;

    if-nez p3, :cond_32

    goto :goto_13

    :cond_32
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_13
    invoke-interface {v0, p1, v1}, Lax1;->setTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    check-cast v0, Lax1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lax1;->setLargeTitleColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_1b
    check-cast v0, Lax1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lax1;->setBlurEffect(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1c
    check-cast v0, Lax1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lax1;->setTitleColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_1d
    check-cast v0, Lax1;

    if-nez p3, :cond_33

    goto :goto_14

    :cond_33
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_14
    invoke-interface {v0, p1, v3}, Lax1;->setTranslucent(Landroid/view/View;Z)V

    return-void

    :pswitch_1e
    check-cast v0, Lax1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lax1;->setUserInterfaceStyle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1f
    check-cast v0, Lax1;

    if-nez p3, :cond_34

    goto :goto_15

    :cond_34
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_15
    invoke-interface {v0, p1, v3}, Lax1;->setSynchronousShadowStateUpdatesEnabled(Landroid/view/View;Z)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x7955e281 -> :sswitch_1f
        -0x6d092b5d -> :sswitch_1e
        -0x6ca400a7 -> :sswitch_1d
        -0x6b402c15 -> :sswitch_1c
        -0x6b085328 -> :sswitch_1b
        -0x69c7227a -> :sswitch_1a
        -0x663e72f5 -> :sswitch_19
        -0x59a25300 -> :sswitch_18
        -0x49058be1 -> :sswitch_17
        -0x48916256 -> :sswitch_16
        -0x413de413 -> :sswitch_15
        -0x41273734 -> :sswitch_14
        -0x3f5e367f -> :sswitch_13
        -0x395ff881 -> :sswitch_12
        -0x17336ac8 -> :sswitch_11
        -0x85931ac -> :sswitch_10
        0x54c50 -> :sswitch_f
        0x5a72f63 -> :sswitch_e
        0x6942258 -> :sswitch_d
        0xaf5e9c1 -> :sswitch_c
        0xe7cf524 -> :sswitch_b
        0x143bc902 -> :sswitch_a
        0x1d3e3364 -> :sswitch_9
        0x3862d70a -> :sswitch_8
        0x3dea1ddb -> :sswitch_7
        0x4a7abaef -> :sswitch_6
        0x4cb7f6d5 -> :sswitch_5
        0x4ef525b1 -> :sswitch_4
        0x5a7d4f68 -> :sswitch_3
        0x5d4078bf -> :sswitch_2
        0x78fc43dd -> :sswitch_1
        0x7d247559 -> :sswitch_0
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

.method private final G0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 5

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "placement"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "inputType"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "autoFocus"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "obscureBackground"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "allowToolbarIntegration"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "tintColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "placeholder"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "shouldShowHintSearchIcon"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "disableBackButtonOverride"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "cancelButtonText"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_0

    :cond_9
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_a
    const-string v1, "hideWhenScrolling"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_0

    :cond_a
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_b
    const-string v1, "hintTextColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_0

    :cond_b
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_c
    const-string v1, "barTintColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto :goto_0

    :cond_c
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_d
    const-string v1, "textColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_0

    :cond_d
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_e
    const-string v1, "autoCapitalize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto :goto_0

    :cond_e
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_f
    const-string v1, "headerIconColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_0

    :cond_f
    move v4, v3

    goto :goto_0

    :sswitch_10
    const-string v1, "hideNavigationBar"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_0

    :cond_10
    move v4, v2

    :goto_0
    const/4 v1, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Ldx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Ldx1;->setPlacement(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1
    check-cast v0, Ldx1;

    if-nez p3, :cond_11

    goto :goto_1

    :cond_11
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_1
    invoke-interface {v0, p1, v1}, Ldx1;->setInputType(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2
    check-cast v0, Ldx1;

    if-nez p3, :cond_12

    goto :goto_2

    :cond_12
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_2
    invoke-interface {v0, p1, v2}, Ldx1;->setAutoFocus(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, Ldx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Ldx1;->setObscureBackground(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, Ldx1;

    if-nez p3, :cond_13

    goto :goto_3

    :cond_13
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_3
    invoke-interface {v0, p1, v3}, Ldx1;->setAllowToolbarIntegration(Landroid/view/View;Z)V

    return-void

    :pswitch_5
    check-cast v0, Ldx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ldx1;->setTintColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_6
    check-cast v0, Ldx1;

    if-nez p3, :cond_14

    goto :goto_4

    :cond_14
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v1}, Ldx1;->setPlaceholder(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, Ldx1;

    if-nez p3, :cond_15

    goto :goto_5

    :cond_15
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, Ldx1;->setShouldShowHintSearchIcon(Landroid/view/View;Z)V

    return-void

    :pswitch_8
    check-cast v0, Ldx1;

    if-nez p3, :cond_16

    goto :goto_6

    :cond_16
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_6
    invoke-interface {v0, p1, v2}, Ldx1;->setDisableBackButtonOverride(Landroid/view/View;Z)V

    return-void

    :pswitch_9
    check-cast v0, Ldx1;

    if-nez p3, :cond_17

    goto :goto_7

    :cond_17
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v1}, Ldx1;->setCancelButtonText(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_a
    check-cast v0, Ldx1;

    if-nez p3, :cond_18

    goto :goto_8

    :cond_18
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, Ldx1;->setHideWhenScrolling(Landroid/view/View;Z)V

    return-void

    :pswitch_b
    check-cast v0, Ldx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ldx1;->setHintTextColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_c
    check-cast v0, Ldx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ldx1;->setBarTintColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_d
    check-cast v0, Ldx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ldx1;->setTextColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_e
    check-cast v0, Ldx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Ldx1;->setAutoCapitalize(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_f
    check-cast v0, Ldx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ldx1;->setHeaderIconColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_10
    check-cast v0, Ldx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Ldx1;->setHideNavigationBar(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6084c0c3 -> :sswitch_10
        -0x575e4da3 -> :sswitch_f
        -0x4fd7d605 -> :sswitch_e
        -0x3f64d1ca -> :sswitch_d
        -0x140ee5ab -> :sswitch_c
        -0xf4f2891 -> :sswitch_b
        -0xb1efa47 -> :sswitch_a
        -0x8b94e67 -> :sswitch_9
        -0x6850513 -> :sswitch_8
        -0x2596c68 -> :sswitch_7
        0x23a88573 -> :sswitch_6
        0x4f219128 -> :sswitch_5
        0x5370a682 -> :sswitch_4
        0x5e763a33 -> :sswitch_3
        0x61a2bc69 -> :sswitch_2
        0x65be6624 -> :sswitch_1
        0x6ade12e5 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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
    .locals 6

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
    const-string v1, "tabBarItemTitleFontSizeActive"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "tabBarItemTitleFontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "tabBarItemRippleColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "tabBarItemTitleFontFamily"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "controlNavigationStateInJS"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "tabBarItemIconColorActive"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "tabBarItemActiveIndicatorEnabled"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "nativeContainerBackgroundColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "tabBarHidden"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "tabBarMinimizeBehavior"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "tabBarItemTitleFontStyle"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "tabBarItemTitleFontColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "tabBarItemTitleFontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto :goto_0

    :cond_c
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_d
    const-string v1, "tabBarBackgroundColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_0

    :cond_d
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_e
    const-string v1, "tabBarItemTitleFontColorActive"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto :goto_0

    :cond_e
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_f
    const-string v1, "tabBarItemActiveIndicatorColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_0

    :cond_f
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_10
    const-string v1, "tabBarItemIconColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_0

    :cond_10
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_11
    const-string v1, "tabBarControllerMode"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_0

    :cond_11
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_12
    const-string v1, "tabBarItemLabelVisibilityMode"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto :goto_0

    :cond_12
    move v4, v2

    goto :goto_0

    :sswitch_13
    const-string v1, "tabBarTintColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto :goto_0

    :cond_13
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/4 v5, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Lfx1;

    if-nez p3, :cond_14

    goto :goto_1

    :cond_14
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_1
    invoke-interface {v0, p1, v1}, Lfx1;->setTabBarItemTitleFontSizeActive(Landroid/view/View;F)V

    return-void

    :pswitch_1
    check-cast v0, Lfx1;

    if-nez p3, :cond_15

    goto :goto_2

    :cond_15
    move-object v5, p3

    check-cast v5, Ljava/lang/String;

    :goto_2
    invoke-interface {v0, p1, v5}, Lfx1;->setTabBarItemTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarItemRippleColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_3
    check-cast v0, Lfx1;

    if-nez p3, :cond_16

    goto :goto_3

    :cond_16
    move-object v5, p3

    check-cast v5, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v5}, Lfx1;->setTabBarItemTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, Lfx1;

    if-nez p3, :cond_17

    goto :goto_4

    :cond_17
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, Lfx1;->setControlNavigationStateInJS(Landroid/view/View;Z)V

    return-void

    :pswitch_5
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarItemIconColorActive(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_6
    check-cast v0, Lfx1;

    if-nez p3, :cond_18

    goto :goto_5

    :cond_18
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_5
    invoke-interface {v0, p1, v2}, Lfx1;->setTabBarItemActiveIndicatorEnabled(Landroid/view/View;Z)V

    return-void

    :pswitch_7
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setNativeContainerBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_8
    check-cast v0, Lfx1;

    if-nez p3, :cond_19

    goto :goto_6

    :cond_19
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_6
    invoke-interface {v0, p1, v3}, Lfx1;->setTabBarHidden(Landroid/view/View;Z)V

    return-void

    :pswitch_9
    check-cast v0, Lfx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lfx1;->setTabBarMinimizeBehavior(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_a
    check-cast v0, Lfx1;

    if-nez p3, :cond_1a

    goto :goto_7

    :cond_1a
    move-object v5, p3

    check-cast v5, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v5}, Lfx1;->setTabBarItemTitleFontStyle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_b
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarItemTitleFontColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_c
    check-cast v0, Lfx1;

    if-nez p3, :cond_1b

    goto :goto_8

    :cond_1b
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_8
    invoke-interface {v0, p1, v1}, Lfx1;->setTabBarItemTitleFontSize(Landroid/view/View;F)V

    return-void

    :pswitch_d
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_e
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarItemTitleFontColorActive(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_f
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarItemActiveIndicatorColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_10
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarItemIconColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_11
    check-cast v0, Lfx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lfx1;->setTabBarControllerMode(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_12
    check-cast v0, Lfx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lfx1;->setTabBarItemLabelVisibilityMode(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_13
    check-cast v0, Lfx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lfx1;->setTabBarTintColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x6fa58976 -> :sswitch_13
        -0x66559048 -> :sswitch_12
        -0x5e66f4c3 -> :sswitch_11
        -0x459b4b07 -> :sswitch_10
        -0x43feb2b5 -> :sswitch_f
        -0x2b572aed -> :sswitch_e
        -0x8ec3549 -> :sswitch_d
        -0x868c189 -> :sswitch_c
        -0x58e6053 -> :sswitch_b
        -0x4aa7205 -> :sswitch_a
        0x89c876e -> :sswitch_9
        0x10948388 -> :sswitch_8
        0x23800f4b -> :sswitch_7
        0x2859cf29 -> :sswitch_6
        0x2991c15f -> :sswitch_5
        0x56f6390e -> :sswitch_4
        0x581bf45a -> :sswitch_3
        0x73624de2 -> :sswitch_2
        0x7554db6e -> :sswitch_1
        0x784ab45d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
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
    .end packed-switch
.end method

.method private final I0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 5

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "imageIconResource"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "selectedIconResourceName"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "tabBarItemBadgeTextColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "tabBarItemTestID"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "tabBarItemBadgeBackgroundColor"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "badgeValue"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "selectedIconImageSource"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "systemItem"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "title"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "standardAppearance"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "drawableIconResourceName"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "scrollEdgeAppearance"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "tabBarItemAccessibilityLabel"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "iconType"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "iconImageSource"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "tabKey"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "isTitleUndefined"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "overrideScrollViewContentInsetAdjustmentBehavior"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "isFocused"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "orientation"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto :goto_0

    :cond_13
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_14
    const-string v1, "iconResourceName"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto :goto_0

    :cond_14
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_15
    const-string v1, "rightScrollEdgeEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_0

    :cond_15
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_16
    const-string v1, "specialEffects"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto :goto_0

    :cond_16
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_17
    const-string v1, "leftScrollEdgeEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_0

    :cond_17
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_18
    const-string v1, "userInterfaceStyle"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_0

    :cond_18
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_19
    const-string v1, "topScrollEdgeEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    move v4, v3

    goto :goto_0

    :sswitch_1a
    const-string v1, "bottomScrollEdgeEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    move v4, v2

    :goto_0
    const/4 v1, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Lgx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0, p1, p3}, Lgx1;->setImageIconResource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_1
    check-cast v0, Lgx1;

    if-nez p3, :cond_1b

    goto :goto_1

    :cond_1b
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_1
    invoke-interface {v0, p1, v1}, Lgx1;->setSelectedIconResourceName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2
    check-cast v0, Lgx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lgx1;->setTabBarItemBadgeTextColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_3
    check-cast v0, Lgx1;

    if-nez p3, :cond_1c

    goto :goto_2

    :cond_1c
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_2
    invoke-interface {v0, p1, v1}, Lgx1;->setTabBarItemTestID(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, Lgx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lgx1;->setTabBarItemBadgeBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_5
    check-cast v0, Lgx1;

    if-nez p3, :cond_1d

    goto :goto_3

    :cond_1d
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v1}, Lgx1;->setBadgeValue(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_6
    check-cast v0, Lgx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0, p1, p3}, Lgx1;->setSelectedIconImageSource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_7
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setSystemItem(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, Lgx1;

    if-nez p3, :cond_1e

    goto :goto_4

    :cond_1e
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v1}, Lgx1;->setTitle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, Lgx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lgx1;->setStandardAppearance(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_a
    check-cast v0, Lgx1;

    if-nez p3, :cond_1f

    goto :goto_5

    :cond_1f
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_5
    invoke-interface {v0, p1, v1}, Lgx1;->setDrawableIconResourceName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_b
    check-cast v0, Lgx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lgx1;->setScrollEdgeAppearance(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_c
    check-cast v0, Lgx1;

    if-nez p3, :cond_20

    goto :goto_6

    :cond_20
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v1}, Lgx1;->setTabBarItemAccessibilityLabel(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_d
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setIconType(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, Lgx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0, p1, p3}, Lgx1;->setIconImageSource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_f
    check-cast v0, Lgx1;

    if-nez p3, :cond_21

    goto :goto_7

    :cond_21
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v1}, Lgx1;->setTabKey(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_10
    check-cast v0, Lgx1;

    if-nez p3, :cond_22

    goto :goto_8

    :cond_22
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, Lgx1;->setIsTitleUndefined(Landroid/view/View;Z)V

    return-void

    :pswitch_11
    check-cast v0, Lgx1;

    if-nez p3, :cond_23

    goto :goto_9

    :cond_23
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_9
    invoke-interface {v0, p1, v3}, Lgx1;->setOverrideScrollViewContentInsetAdjustmentBehavior(Landroid/view/View;Z)V

    return-void

    :pswitch_12
    check-cast v0, Lgx1;

    if-nez p3, :cond_24

    goto :goto_a

    :cond_24
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_a
    invoke-interface {v0, p1, v2}, Lgx1;->setIsFocused(Landroid/view/View;Z)V

    return-void

    :pswitch_13
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setOrientation(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_14
    check-cast v0, Lgx1;

    if-nez p3, :cond_25

    goto :goto_b

    :cond_25
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v1}, Lgx1;->setIconResourceName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_15
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setRightScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_16
    check-cast v0, Lgx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0, p1, p3}, Lgx1;->setSpecialEffects(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :pswitch_17
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setLeftScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_18
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setUserInterfaceStyle(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_19
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setTopScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    check-cast v0, Lgx1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, Lgx1;->setBottomScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x76b75f5a -> :sswitch_1a
        -0x6f92cc30 -> :sswitch_19
        -0x6d092b5d -> :sswitch_18
        -0x6ac1917e -> :sswitch_17
        -0x698ec1f7 -> :sswitch_16
        -0x61113969 -> :sswitch_15
        -0x5cfb612e -> :sswitch_14
        -0x55cd0a30 -> :sswitch_13
        -0x4bbf2d13 -> :sswitch_12
        -0x46b8123f -> :sswitch_11
        -0x4591f65e -> :sswitch_10
        -0x34893d76 -> :sswitch_f
        -0x2e499ce3 -> :sswitch_e
        -0x2bfba4ad -> :sswitch_d
        -0x21486f69 -> :sswitch_c
        -0x101cf9d2 -> :sswitch_b
        -0xa39870 -> :sswitch_a
        0x1b12f01 -> :sswitch_9
        0x6942258 -> :sswitch_8
        0x264cb1e2 -> :sswitch_7
        0x3bb23f02 -> :sswitch_6
        0x3fe5d38e -> :sswitch_5
        0x5a8bcac3 -> :sswitch_4
        0x5dffc4fe -> :sswitch_3
        0x5f200ca4 -> :sswitch_2
        0x78843f8d -> :sswitch_1
        0x7db7a8a2 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "cy"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "cx"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "r"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto :goto_0

    :cond_16
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_17
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_0

    :cond_17
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_18
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_0

    :cond_18
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_19
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1a
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1b
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_0

    :cond_1b
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1c
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_0

    :cond_1c
    move v4, v2

    goto :goto_0

    :sswitch_1d
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, Lhx1;

    if-nez p3, :cond_1e

    goto :goto_1

    :cond_1e
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, Lhx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, Lhx1;

    if-nez p3, :cond_1f

    goto :goto_2

    :cond_1f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, Lhx1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, Lhx1;

    if-nez p3, :cond_20

    goto :goto_3

    :cond_20
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, Lhx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, Lhx1;

    if-nez p3, :cond_21

    goto :goto_4

    :cond_21
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, Lhx1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, Lhx1;

    if-nez p3, :cond_22

    goto :goto_5

    :cond_22
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, Lhx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, Lhx1;

    if-nez p3, :cond_23

    goto :goto_6

    :cond_23
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v6}, Lhx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_8
    check-cast v0, Lhx1;

    if-nez p3, :cond_24

    goto :goto_7

    :cond_24
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, Lhx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, Lhx1;

    if-nez p3, :cond_25

    goto :goto_8

    :cond_25
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, Lhx1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_a
    check-cast v0, Lhx1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lhx1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_b
    check-cast v0, Lhx1;

    if-nez p3, :cond_26

    goto :goto_9

    :cond_26
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_9
    invoke-interface {v0, p1, v1}, Lhx1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_c
    check-cast v0, Lhx1;

    if-nez p3, :cond_27

    goto :goto_a

    :cond_27
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, Lhx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_d
    check-cast v0, Lhx1;

    if-nez p3, :cond_28

    goto :goto_b

    :cond_28
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, Lhx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_f
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setCy(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_10
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setCx(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_11
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setR(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_12
    check-cast v0, Lhx1;

    if-nez p3, :cond_29

    goto :goto_c

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_c
    invoke-interface {v0, p1, v1}, Lhx1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_13
    check-cast v0, Lhx1;

    if-nez p3, :cond_2a

    goto :goto_d

    :cond_2a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_d
    invoke-interface {v0, p1, v5}, Lhx1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_14
    check-cast v0, Lhx1;

    if-nez p3, :cond_2b

    goto :goto_e

    :cond_2b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_e
    invoke-interface {v0, p1, v6}, Lhx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_15
    check-cast v0, Lhx1;

    if-nez p3, :cond_2c

    goto :goto_f

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, Lhx1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_16
    check-cast v0, Lhx1;

    if-nez p3, :cond_2d

    goto :goto_10

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_10
    invoke-interface {v0, p1, v2}, Lhx1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_17
    check-cast v0, Lhx1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lhx1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_18
    check-cast v0, Lhx1;

    if-nez p3, :cond_2e

    goto :goto_11

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, Lhx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_19
    check-cast v0, Lhx1;

    if-nez p3, :cond_2f

    goto :goto_12

    :cond_2f
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, Lhx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    check-cast v0, Lhx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lhx1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1b
    check-cast v0, Lhx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lhx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1c
    if-nez p3, :cond_30

    goto :goto_13

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_13
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1d
    check-cast v0, Lhx1;

    if-nez p3, :cond_31

    goto :goto_14

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, Lhx1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4bf73488 -> :sswitch_1d
        -0x4b8807f5 -> :sswitch_1c
        -0x4072683f -> :sswitch_1b
        -0x3b3da15f -> :sswitch_1a
        -0x37a9a5bf -> :sswitch_19
        -0x37a98852 -> :sswitch_18
        -0x352a89c8 -> :sswitch_17
        -0x2b7578e1 -> :sswitch_16
        -0x18d3d54d -> :sswitch_15
        -0x117e564a -> :sswitch_14
        -0x3330ef8 -> :sswitch_13
        -0x2a83503 -> :sswitch_12
        0x72 -> :sswitch_11
        0xc75 -> :sswitch_10
        0xc76 -> :sswitch_f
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
    const/16 v4, 0x1d

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "responsible"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v4, 0x1c

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "strokeLinejoin"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v4, 0x1b

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v4, 0x1a

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "strokeLinecap"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v4, 0x19

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_6
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "strokeDasharray"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "fontSize"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_0

    :cond_8
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_9
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    :cond_9
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_a
    const-string v1, "vectorEffect"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_0

    :cond_a
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_b
    const-string v1, "color"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_0

    :cond_b
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_c
    const-string v1, "strokeMiterlimit"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_0

    :cond_c
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_d
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_0

    :cond_d
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_e
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_0

    :cond_e
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_f
    const-string v1, "font"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_0

    :cond_f
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_10
    const-string v1, "fill"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_0

    :cond_10
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_11
    const-string v1, "strokeDashoffset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    goto/16 :goto_0

    :cond_11
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_12
    const-string v1, "fillOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_0

    :cond_12
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_13
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_0

    :cond_13
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_14
    const-string v1, "strokeOpacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_0

    :cond_14
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_15
    const-string v1, "fillRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_0

    :cond_15
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_16
    const-string v1, "fontWeight"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto :goto_0

    :cond_16
    const/4 v4, 0x7

    goto :goto_0

    :sswitch_17
    const-string v1, "stroke"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_0

    :cond_17
    const/4 v4, 0x6

    goto :goto_0

    :sswitch_18
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_0

    :cond_18
    const/4 v4, 0x5

    goto :goto_0

    :sswitch_19
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_0

    :cond_19
    const/4 v4, 0x4

    goto :goto_0

    :sswitch_1a
    const-string v1, "propList"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_0

    :cond_1a
    const/4 v4, 0x3

    goto :goto_0

    :sswitch_1b
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_0

    :cond_1b
    const/4 v4, 0x2

    goto :goto_0

    :sswitch_1c
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_0

    :cond_1c
    move v4, v2

    goto :goto_0

    :sswitch_1d
    const-string v1, "filter"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    goto :goto_0

    :cond_1d
    move v4, v3

    :goto_0
    const/4 v1, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_1
    check-cast v0, Lix1;

    if-nez p3, :cond_1e

    goto :goto_1

    :cond_1e
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    :goto_1
    invoke-interface {v0, p1, v3}, Lix1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, Lix1;

    if-nez p3, :cond_1f

    goto :goto_2

    :cond_1f
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_2
    invoke-interface {v0, p1, v3}, Lix1;->setStrokeLinejoin(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, Lix1;

    if-nez p3, :cond_20

    goto :goto_3

    :cond_20
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_3
    invoke-interface {v0, p1, v6}, Lix1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, Lix1;

    if-nez p3, :cond_21

    goto :goto_4

    :cond_21
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_4
    invoke-interface {v0, p1, v3}, Lix1;->setStrokeLinecap(Landroid/view/View;I)V

    return-void

    :pswitch_5
    check-cast v0, Lix1;

    if-nez p3, :cond_22

    goto :goto_5

    :cond_22
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_5
    invoke-interface {v0, p1, v3}, Lix1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_6
    check-cast v0, Lix1;

    if-nez p3, :cond_23

    goto :goto_6

    :cond_23
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v6}, Lix1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_8
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setFontSize(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_9
    check-cast v0, Lix1;

    if-nez p3, :cond_24

    goto :goto_7

    :cond_24
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v6}, Lix1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_a
    check-cast v0, Lix1;

    if-nez p3, :cond_25

    goto :goto_8

    :cond_25
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v3

    :goto_8
    invoke-interface {v0, p1, v3}, Lix1;->setVectorEffect(Landroid/view/View;I)V

    return-void

    :pswitch_b
    check-cast v0, Lix1;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p3, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lix1;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    return-void

    :pswitch_c
    check-cast v0, Lix1;

    if-nez p3, :cond_26

    goto :goto_9

    :cond_26
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_9
    invoke-interface {v0, p1, v1}, Lix1;->setStrokeMiterlimit(Landroid/view/View;F)V

    return-void

    :pswitch_d
    check-cast v0, Lix1;

    if-nez p3, :cond_27

    goto :goto_a

    :cond_27
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v6}, Lix1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_e
    check-cast v0, Lix1;

    if-nez p3, :cond_28

    goto :goto_b

    :cond_28
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_b
    invoke-interface {v0, p1, v6}, Lix1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_f
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setFont(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_10
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_11
    check-cast v0, Lix1;

    if-nez p3, :cond_29

    goto :goto_c

    :cond_29
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v1

    :goto_c
    invoke-interface {v0, p1, v1}, Lix1;->setStrokeDashoffset(Landroid/view/View;F)V

    return-void

    :pswitch_12
    check-cast v0, Lix1;

    if-nez p3, :cond_2a

    goto :goto_d

    :cond_2a
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_d
    invoke-interface {v0, p1, v5}, Lix1;->setFillOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_13
    check-cast v0, Lix1;

    if-nez p3, :cond_2b

    goto :goto_e

    :cond_2b
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_e
    invoke-interface {v0, p1, v6}, Lix1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_14
    check-cast v0, Lix1;

    if-nez p3, :cond_2c

    goto :goto_f

    :cond_2c
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_f
    invoke-interface {v0, p1, v5}, Lix1;->setStrokeOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_15
    check-cast v0, Lix1;

    if-nez p3, :cond_2d

    goto :goto_10

    :cond_2d
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_10
    invoke-interface {v0, p1, v2}, Lix1;->setFillRule(Landroid/view/View;I)V

    return-void

    :pswitch_16
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setFontWeight(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_17
    check-cast v0, Lix1;

    new-instance p2, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-direct {p2, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2}, Lix1;->setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    return-void

    :pswitch_18
    check-cast v0, Lix1;

    if-nez p3, :cond_2e

    goto :goto_11

    :cond_2e
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_11
    invoke-interface {v0, p1, v6}, Lix1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_19
    check-cast v0, Lix1;

    if-nez p3, :cond_2f

    goto :goto_12

    :cond_2f
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_12
    invoke-interface {v0, p1, v6}, Lix1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    check-cast v0, Lix1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lix1;->setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1b
    check-cast v0, Lix1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Lix1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_1c
    if-nez p3, :cond_30

    goto :goto_13

    :cond_30
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result v5

    :goto_13
    invoke-virtual {v0, p1, v5}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :pswitch_1d
    check-cast v0, Lix1;

    if-nez p3, :cond_31

    goto :goto_14

    :cond_31
    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    :goto_14
    invoke-interface {v0, p1, v6}, Lix1;->setFilter(Landroid/view/View;Ljava/lang/String;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4bf73488 -> :sswitch_1d
        -0x4b8807f5 -> :sswitch_1c
        -0x4072683f -> :sswitch_1b
        -0x3b3da15f -> :sswitch_1a
        -0x37a9a5bf -> :sswitch_19
        -0x37a98852 -> :sswitch_18
        -0x352a89c8 -> :sswitch_17
        -0x2bc67c59 -> :sswitch_16
        -0x2b7578e1 -> :sswitch_15
        -0x18d3d54d -> :sswitch_14
        -0x117e564a -> :sswitch_13
        -0x3330ef8 -> :sswitch_12
        -0x2a83503 -> :sswitch_11
        0x2ff583 -> :sswitch_10
        0x300c4f -> :sswitch_f
        0x3306ec -> :sswitch_e
        0x337a8b -> :sswitch_d
        0x4b3162e -> :sswitch_c
        0x5a72f63 -> :sswitch_b
        0x63a48b4 -> :sswitch_a
        0xcf0d448 -> :sswitch_9
        0x15caa0f0 -> :sswitch_8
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
    const/16 v3, 0xb

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "display"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v3, 0xa

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "clipRule"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v3, 0x9

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "clipPath"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v3, 0x8

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "markerStart"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v3, 0x7

    goto :goto_0

    :sswitch_5
    const-string v1, "name"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    const/4 v3, 0x6

    goto :goto_0

    :sswitch_6
    const-string v1, "mask"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_0

    :cond_6
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_7
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_8
    const-string v1, "markerMid"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_0

    :cond_8
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_9
    const-string v1, "markerEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_0

    :cond_9
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_a
    const-string v1, "matrix"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_0

    :cond_a
    const/4 v3, 0x1

    goto :goto_0

    :sswitch_b
    const-string v1, "opacity"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_0

    :cond_b
    move v3, v2

    :goto_0
    const/4 v1, 0x0

    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, Ljx1;

    if-nez p3, :cond_c

    goto :goto_1

    :cond_c
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_1
    invoke-interface {v0, p1, v2}, Ljx1;->setResponsible(Landroid/view/View;Z)V

    return-void

    :pswitch_1
    check-cast v0, Ljx1;

    if-nez p3, :cond_d

    goto :goto_2

    :cond_d
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_2
    invoke-interface {v0, p1, v1}, Ljx1;->setDisplay(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_2
    check-cast v0, Ljx1;

    if-nez p3, :cond_e

    goto :goto_3

    :cond_e
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_3
    invoke-interface {v0, p1, v2}, Ljx1;->setClipRule(Landroid/view/View;I)V

    return-void

    :pswitch_3
    check-cast v0, Ljx1;

    if-nez p3, :cond_f

    goto :goto_4

    :cond_f
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_4
    invoke-interface {v0, p1, v1}, Ljx1;->setClipPath(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, Ljx1;

    if-nez p3, :cond_10

    goto :goto_5

    :cond_10
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_5
    invoke-interface {v0, p1, v1}, Ljx1;->setMarkerStart(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v0, Ljx1;

    if-nez p3, :cond_11

    goto :goto_6

    :cond_11
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_6
    invoke-interface {v0, p1, v1}, Ljx1;->setName(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_6
    check-cast v0, Ljx1;

    if-nez p3, :cond_12

    goto :goto_7

    :cond_12
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_7
    invoke-interface {v0, p1, v1}, Ljx1;->setMask(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_7
    check-cast v0, Ljx1;

    if-nez p3, :cond_13

    goto :goto_8

    :cond_13
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_8
    invoke-interface {v0, p1, v1}, Ljx1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_8
    check-cast v0, Ljx1;

    if-nez p3, :cond_14

    goto :goto_9

    :cond_14
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_9
    invoke-interface {v0, p1, v1}, Ljx1;->setMarkerMid(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_9
    check-cast v0, Ljx1;

    if-nez p3, :cond_15

    goto :goto_a

    :cond_15
    move-object v1, p3

    check-cast v1, Ljava/lang/String;

    :goto_a
    invoke-interface {v0, p1, v1}, Ljx1;->setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_a
    check-cast v0, Ljx1;

    check-cast p3, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v0, p1, p3}, Ljx1;->setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :pswitch_b
    if-nez p3, :cond_16

    const/high16 p2, 0x3f800000    # 1.0f

    goto :goto_b

    :cond_16
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->floatValue()F

    move-result p2

    :goto_b
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->setOpacity(Landroid/view/View;F)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4b8807f5 -> :sswitch_b
        -0x4072683f -> :sswitch_a
        -0x37a9a5bf -> :sswitch_9
        -0x37a98852 -> :sswitch_8
        -0x117e564a -> :sswitch_7
        0x3306ec -> :sswitch_6
        0x337a8b -> :sswitch_5
        0xcf0d448 -> :sswitch_4
        0x36b25395 -> :sswitch_3
        0x36b3866c -> :sswitch_2
        0x63a518c2 -> :sswitch_1
        0x6e2146f6 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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


# virtual methods
.method public R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    iget v4, v0, Ln9;->c:I

    const/16 v5, 0x12

    const/16 v6, 0x11

    const/16 v7, 0x10

    const/16 v8, 0xf

    const/16 v9, 0xe

    const/16 v10, 0xd

    const/16 v11, 0xc

    const/16 v12, 0xb

    const-wide/16 v13, 0x0

    const/16 v15, 0xa

    const/16 v16, 0x9

    const/16 v17, 0x8

    const/16 v18, 0x7

    const/16 v19, 0x0

    const/16 v20, 0x6

    const/16 v21, 0x5

    const/16 v22, 0x4

    const/16 v23, 0x3

    const/16 v24, 0x2

    const/16 v25, -0x1

    const/16 v26, 0x1

    const/16 v27, 0x0

    packed-switch v4, :pswitch_data_0

    :pswitch_0
    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_1
    invoke-direct/range {p0 .. p3}, Ln9;->L0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_2
    invoke-direct/range {p0 .. p3}, Ln9;->K0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_3
    invoke-direct/range {p0 .. p3}, Ln9;->J0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_4
    invoke-direct/range {p0 .. p3}, Ln9;->I0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_5
    invoke-direct/range {p0 .. p3}, Ln9;->H0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_6
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_0

    :goto_0
    move/from16 v24, v25

    goto :goto_1

    :sswitch_0
    const-string v5, "activityMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :sswitch_1
    const-string v5, "screenKey"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    move/from16 v24, v26

    goto :goto_1

    :sswitch_2
    const-string v5, "preventNativeDismiss"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    move/from16 v24, v27

    :cond_2
    :goto_1
    packed-switch v24, :pswitch_data_1

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_6

    :pswitch_7
    check-cast v4, Lex1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lex1;->setActivityMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_6

    :pswitch_8
    check-cast v4, Lex1;

    if-nez v3, :cond_3

    :goto_2
    move-object/from16 v2, v19

    goto :goto_3

    :cond_3
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_2

    :goto_3
    invoke-interface {v4, v1, v2}, Lex1;->setScreenKey(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_6

    :pswitch_9
    check-cast v4, Lex1;

    if-nez v3, :cond_4

    :goto_4
    move/from16 v2, v27

    goto :goto_5

    :cond_4
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_4

    :goto_5
    invoke-interface {v4, v1, v2}, Lex1;->setPreventNativeDismiss(Landroid/view/View;Z)V

    :goto_6
    return-void

    :pswitch_a
    invoke-direct/range {p0 .. p3}, Ln9;->G0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "iosPreventReattachmentOfDismissedScreens"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_9

    :cond_5
    iget-object v2, v0, LA;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/BaseViewManager;

    check-cast v2, Lcx1;

    if-nez v3, :cond_6

    :goto_7
    move/from16 v3, v26

    goto :goto_8

    :cond_6
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_7

    :goto_8
    invoke-interface {v2, v1, v3}, Lcx1;->setIosPreventReattachmentOfDismissedScreens(Landroid/view/View;Z)V

    :goto_9
    return-void

    :pswitch_c
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_1

    :goto_a
    move/from16 v24, v25

    goto :goto_b

    :sswitch_3
    const-string v5, "hidesSharedBackground"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_a

    :sswitch_4
    const-string v5, "type"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_a

    :cond_7
    move/from16 v24, v26

    goto :goto_b

    :sswitch_5
    const-string v5, "synchronousShadowStateUpdatesEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_a

    :cond_8
    move/from16 v24, v27

    :cond_9
    :goto_b
    packed-switch v24, :pswitch_data_2

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_10

    :pswitch_d
    check-cast v4, Lbx1;

    if-nez v3, :cond_a

    :goto_c
    move/from16 v2, v27

    goto :goto_d

    :cond_a
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_c

    :goto_d
    invoke-interface {v4, v1, v2}, Lbx1;->setHidesSharedBackground(Landroid/view/View;Z)V

    goto :goto_10

    :pswitch_e
    check-cast v4, Lbx1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lbx1;->setType(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_10

    :pswitch_f
    check-cast v4, Lbx1;

    if-nez v3, :cond_b

    :goto_e
    move/from16 v2, v27

    goto :goto_f

    :cond_b
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_e

    :goto_f
    invoke-interface {v4, v1, v2}, Lbx1;->setSynchronousShadowStateUpdatesEnabled(Landroid/view/View;Z)V

    :goto_10
    return-void

    :pswitch_10
    invoke-direct/range {p0 .. p3}, Ln9;->F0(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_11
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v13

    sparse-switch v13, :sswitch_data_2

    :goto_11
    move/from16 v5, v25

    goto/16 :goto_12

    :sswitch_6
    const-string v5, "sheetExpandsWhenScrolledToEdge"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    goto :goto_11

    :cond_c
    const/16 v5, 0x28

    goto/16 :goto_12

    :sswitch_7
    const-string v5, "androidResetScreenShadowStateOnOrientationChangeEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d

    goto :goto_11

    :cond_d
    const/16 v5, 0x27

    goto/16 :goto_12

    :sswitch_8
    const-string v5, "nativeBackButtonDismissalEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e

    goto :goto_11

    :cond_e
    const/16 v5, 0x26

    goto/16 :goto_12

    :sswitch_9
    const-string v5, "statusBarAnimation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_f

    goto :goto_11

    :cond_f
    const/16 v5, 0x25

    goto/16 :goto_12

    :sswitch_a
    const-string v5, "sheetGrabberVisible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10

    goto :goto_11

    :cond_10
    const/16 v5, 0x24

    goto/16 :goto_12

    :sswitch_b
    const-string v5, "sheetDefaultResizeAnimationEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    goto :goto_11

    :cond_11
    const/16 v5, 0x23

    goto/16 :goto_12

    :sswitch_c
    const-string v5, "sheetElevation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    goto :goto_11

    :cond_12
    const/16 v5, 0x22

    goto/16 :goto_12

    :sswitch_d
    const-string v5, "ios26AllowInteractionsDuringTransition"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13

    goto :goto_11

    :cond_13
    const/16 v5, 0x21

    goto/16 :goto_12

    :sswitch_e
    const-string v5, "navigationBarTranslucent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14

    goto :goto_11

    :cond_14
    const/16 v5, 0x20

    goto/16 :goto_12

    :sswitch_f
    const-string v5, "customAnimationOnSwipe"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    goto/16 :goto_11

    :cond_15
    const/16 v5, 0x1f

    goto/16 :goto_12

    :sswitch_10
    const-string v5, "swipeDirection"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16

    goto/16 :goto_11

    :cond_16
    const/16 v5, 0x1e

    goto/16 :goto_12

    :sswitch_11
    const-string v5, "sheetShouldOverflowTopInset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_17

    goto/16 :goto_11

    :cond_17
    const/16 v5, 0x1d

    goto/16 :goto_12

    :sswitch_12
    const-string v5, "transitionDuration"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_18

    goto/16 :goto_11

    :cond_18
    const/16 v5, 0x1c

    goto/16 :goto_12

    :sswitch_13
    const-string v5, "sheetLargestUndimmedDetent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_19

    goto/16 :goto_11

    :cond_19
    const/16 v5, 0x1b

    goto/16 :goto_12

    :sswitch_14
    const-string v5, "screenOrientation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1a

    goto/16 :goto_11

    :cond_1a
    const/16 v5, 0x1a

    goto/16 :goto_12

    :sswitch_15
    const-string v5, "gestureResponseDistance"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    goto/16 :goto_11

    :cond_1b
    const/16 v5, 0x19

    goto/16 :goto_12

    :sswitch_16
    const-string v5, "fullScreenSwipeEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1c

    goto/16 :goto_11

    :cond_1c
    const/16 v5, 0x18

    goto/16 :goto_12

    :sswitch_17
    const-string v5, "statusBarHidden"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1d

    goto/16 :goto_11

    :cond_1d
    const/16 v5, 0x17

    goto/16 :goto_12

    :sswitch_18
    const-string v5, "preventNativeDismiss"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1e

    goto/16 :goto_11

    :cond_1e
    const/16 v5, 0x16

    goto/16 :goto_12

    :sswitch_19
    const-string v5, "replaceAnimation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1f

    goto/16 :goto_11

    :cond_1f
    const/16 v5, 0x15

    goto/16 :goto_12

    :sswitch_1a
    const-string v5, "sheetAllowedDetents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_20

    goto/16 :goto_11

    :cond_20
    const/16 v5, 0x14

    goto/16 :goto_12

    :sswitch_1b
    const-string v5, "sheetInitialDetent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_21

    goto/16 :goto_11

    :cond_21
    const/16 v5, 0x13

    goto/16 :goto_12

    :sswitch_1c
    const-string v6, "screenId"

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_34

    goto/16 :goto_11

    :sswitch_1d
    const-string v5, "navigationBarColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_22

    goto/16 :goto_11

    :cond_22
    move v5, v6

    goto/16 :goto_12

    :sswitch_1e
    const-string v5, "stackAnimation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_23

    goto/16 :goto_11

    :cond_23
    move v5, v7

    goto/16 :goto_12

    :sswitch_1f
    const-string v5, "fullScreenSwipeShadowEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_24

    goto/16 :goto_11

    :cond_24
    move v5, v8

    goto/16 :goto_12

    :sswitch_20
    const-string v5, "statusBarStyle"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_25

    goto/16 :goto_11

    :cond_25
    move v5, v9

    goto/16 :goto_12

    :sswitch_21
    const-string v5, "statusBarColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_26

    goto/16 :goto_11

    :cond_26
    move v5, v10

    goto/16 :goto_12

    :sswitch_22
    const-string v5, "activityState"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_27

    goto/16 :goto_11

    :cond_27
    move v5, v11

    goto/16 :goto_12

    :sswitch_23
    const-string v5, "stackPresentation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_28

    goto/16 :goto_11

    :cond_28
    move v5, v12

    goto/16 :goto_12

    :sswitch_24
    const-string v5, "statusBarTranslucent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_29

    goto/16 :goto_11

    :cond_29
    move v5, v15

    goto/16 :goto_12

    :sswitch_25
    const-string v5, "navigationBarHidden"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2a

    goto/16 :goto_11

    :cond_2a
    move/from16 v5, v16

    goto/16 :goto_12

    :sswitch_26
    const-string v5, "sheetCornerRadius"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2b

    goto/16 :goto_11

    :cond_2b
    move/from16 v5, v17

    goto/16 :goto_12

    :sswitch_27
    const-string v5, "rightScrollEdgeEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2c

    goto/16 :goto_11

    :cond_2c
    move/from16 v5, v18

    goto :goto_12

    :sswitch_28
    const-string v5, "hideKeyboardOnSwipe"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2d

    goto/16 :goto_11

    :cond_2d
    move/from16 v5, v20

    goto :goto_12

    :sswitch_29
    const-string v5, "leftScrollEdgeEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2e

    goto/16 :goto_11

    :cond_2e
    move/from16 v5, v21

    goto :goto_12

    :sswitch_2a
    const-string v5, "gestureEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2f

    goto/16 :goto_11

    :cond_2f
    move/from16 v5, v22

    goto :goto_12

    :sswitch_2b
    const-string v5, "topScrollEdgeEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_30

    goto/16 :goto_11

    :cond_30
    move/from16 v5, v23

    goto :goto_12

    :sswitch_2c
    const-string v5, "homeIndicatorHidden"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_31

    goto/16 :goto_11

    :cond_31
    move/from16 v5, v24

    goto :goto_12

    :sswitch_2d
    const-string v5, "bottomScrollEdgeEffect"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_32

    goto/16 :goto_11

    :cond_32
    move/from16 v5, v26

    goto :goto_12

    :sswitch_2e
    const-string v5, "synchronousShadowStateUpdatesEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_33

    goto/16 :goto_11

    :cond_33
    move/from16 v5, v27

    :cond_34
    :goto_12
    const/high16 v6, -0x40800000    # -1.0f

    packed-switch v5, :pswitch_data_3

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_46

    :pswitch_12
    check-cast v4, LZw1;

    if-nez v3, :cond_35

    :goto_13
    move/from16 v2, v27

    goto :goto_14

    :cond_35
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_13

    :goto_14
    invoke-interface {v4, v1, v2}, LZw1;->setSheetExpandsWhenScrolledToEdge(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_13
    check-cast v4, LZw1;

    if-nez v3, :cond_36

    :goto_15
    move/from16 v2, v26

    goto :goto_16

    :cond_36
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_15

    :goto_16
    invoke-interface {v4, v1, v2}, LZw1;->setAndroidResetScreenShadowStateOnOrientationChangeEnabled(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_14
    check-cast v4, LZw1;

    if-nez v3, :cond_37

    :goto_17
    move/from16 v2, v27

    goto :goto_18

    :cond_37
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_17

    :goto_18
    invoke-interface {v4, v1, v2}, LZw1;->setNativeBackButtonDismissalEnabled(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_15
    check-cast v4, LZw1;

    if-nez v3, :cond_38

    :goto_19
    move-object/from16 v2, v19

    goto :goto_1a

    :cond_38
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_19

    :goto_1a
    invoke-interface {v4, v1, v2}, LZw1;->setStatusBarAnimation(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_16
    check-cast v4, LZw1;

    if-nez v3, :cond_39

    :goto_1b
    move/from16 v2, v27

    goto :goto_1c

    :cond_39
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_1b

    :goto_1c
    invoke-interface {v4, v1, v2}, LZw1;->setSheetGrabberVisible(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_17
    check-cast v4, LZw1;

    if-nez v3, :cond_3a

    :goto_1d
    move/from16 v2, v26

    goto :goto_1e

    :cond_3a
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_1d

    :goto_1e
    invoke-interface {v4, v1, v2}, LZw1;->setSheetDefaultResizeAnimationEnabled(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_18
    check-cast v4, LZw1;

    if-nez v3, :cond_3b

    const/16 v2, 0x18

    goto :goto_1f

    :cond_3b
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_1f
    invoke-interface {v4, v1, v2}, LZw1;->setSheetElevation(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_19
    check-cast v4, LZw1;

    if-nez v3, :cond_3c

    :goto_20
    move/from16 v2, v26

    goto :goto_21

    :cond_3c
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_20

    :goto_21
    invoke-interface {v4, v1, v2}, LZw1;->setIos26AllowInteractionsDuringTransition(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_1a
    check-cast v4, LZw1;

    if-nez v3, :cond_3d

    :goto_22
    move/from16 v2, v27

    goto :goto_23

    :cond_3d
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_22

    :goto_23
    invoke-interface {v4, v1, v2}, LZw1;->setNavigationBarTranslucent(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_1b
    check-cast v4, LZw1;

    if-nez v3, :cond_3e

    :goto_24
    move/from16 v2, v27

    goto :goto_25

    :cond_3e
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_24

    :goto_25
    invoke-interface {v4, v1, v2}, LZw1;->setCustomAnimationOnSwipe(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_1c
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setSwipeDirection(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_1d
    check-cast v4, LZw1;

    if-nez v3, :cond_3f

    :goto_26
    move/from16 v2, v27

    goto :goto_27

    :cond_3f
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_26

    :goto_27
    invoke-interface {v4, v1, v2}, LZw1;->setSheetShouldOverflowTopInset(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_1e
    check-cast v4, LZw1;

    if-nez v3, :cond_40

    const/16 v2, 0x1f4

    goto :goto_28

    :cond_40
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_28
    invoke-interface {v4, v1, v2}, LZw1;->setTransitionDuration(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_1f
    check-cast v4, LZw1;

    if-nez v3, :cond_41

    :goto_29
    move/from16 v2, v25

    goto :goto_2a

    :cond_41
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v25

    goto :goto_29

    :goto_2a
    invoke-interface {v4, v1, v2}, LZw1;->setSheetLargestUndimmedDetent(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_20
    check-cast v4, LZw1;

    if-nez v3, :cond_42

    :goto_2b
    move-object/from16 v2, v19

    goto :goto_2c

    :cond_42
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_2b

    :goto_2c
    invoke-interface {v4, v1, v2}, LZw1;->setScreenOrientation(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_21
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, LZw1;->setGestureResponseDistance(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_46

    :pswitch_22
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setFullScreenSwipeEnabled(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_23
    check-cast v4, LZw1;

    if-nez v3, :cond_43

    :goto_2d
    move/from16 v2, v27

    goto :goto_2e

    :cond_43
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_2d

    :goto_2e
    invoke-interface {v4, v1, v2}, LZw1;->setStatusBarHidden(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_24
    check-cast v4, LZw1;

    if-nez v3, :cond_44

    :goto_2f
    move/from16 v2, v27

    goto :goto_30

    :cond_44
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_2f

    :goto_30
    invoke-interface {v4, v1, v2}, LZw1;->setPreventNativeDismiss(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_25
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setReplaceAnimation(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_26
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LZw1;->setSheetAllowedDetents(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_46

    :pswitch_27
    check-cast v4, LZw1;

    if-nez v3, :cond_45

    :goto_31
    move/from16 v2, v27

    goto :goto_32

    :cond_45
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_31

    :goto_32
    invoke-interface {v4, v1, v2}, LZw1;->setSheetInitialDetent(Landroid/view/View;I)V

    goto/16 :goto_46

    :pswitch_28
    check-cast v4, LZw1;

    if-nez v3, :cond_46

    const-string v2, ""

    goto :goto_33

    :cond_46
    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    :goto_33
    invoke-interface {v4, v1, v2}, LZw1;->setScreenId(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_29
    check-cast v4, LZw1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LZw1;->setNavigationBarColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_46

    :pswitch_2a
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setStackAnimation(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_2b
    check-cast v4, LZw1;

    if-nez v3, :cond_47

    :goto_34
    move/from16 v2, v26

    goto :goto_35

    :cond_47
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_34

    :goto_35
    invoke-interface {v4, v1, v2}, LZw1;->setFullScreenSwipeShadowEnabled(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_2c
    check-cast v4, LZw1;

    if-nez v3, :cond_48

    :goto_36
    move-object/from16 v2, v19

    goto :goto_37

    :cond_48
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_36

    :goto_37
    invoke-interface {v4, v1, v2}, LZw1;->setStatusBarStyle(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_2d
    check-cast v4, LZw1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LZw1;->setStatusBarColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_46

    :pswitch_2e
    check-cast v4, LZw1;

    if-nez v3, :cond_49

    goto :goto_38

    :cond_49
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_38
    invoke-interface {v4, v1, v6}, LZw1;->setActivityState(Landroid/view/View;F)V

    goto/16 :goto_46

    :pswitch_2f
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setStackPresentation(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_30
    check-cast v4, LZw1;

    if-nez v3, :cond_4a

    :goto_39
    move/from16 v2, v27

    goto :goto_3a

    :cond_4a
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_39

    :goto_3a
    invoke-interface {v4, v1, v2}, LZw1;->setStatusBarTranslucent(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_31
    check-cast v4, LZw1;

    if-nez v3, :cond_4b

    :goto_3b
    move/from16 v2, v27

    goto :goto_3c

    :cond_4b
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_3b

    :goto_3c
    invoke-interface {v4, v1, v2}, LZw1;->setNavigationBarHidden(Landroid/view/View;Z)V

    goto/16 :goto_46

    :pswitch_32
    check-cast v4, LZw1;

    if-nez v3, :cond_4c

    goto :goto_3d

    :cond_4c
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v6

    :goto_3d
    invoke-interface {v4, v1, v6}, LZw1;->setSheetCornerRadius(Landroid/view/View;F)V

    goto/16 :goto_46

    :pswitch_33
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setRightScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_46

    :pswitch_34
    check-cast v4, LZw1;

    if-nez v3, :cond_4d

    :goto_3e
    move/from16 v2, v27

    goto :goto_3f

    :cond_4d
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_3e

    :goto_3f
    invoke-interface {v4, v1, v2}, LZw1;->setHideKeyboardOnSwipe(Landroid/view/View;Z)V

    goto :goto_46

    :pswitch_35
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setLeftScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_46

    :pswitch_36
    check-cast v4, LZw1;

    if-nez v3, :cond_4e

    :goto_40
    move/from16 v2, v26

    goto :goto_41

    :cond_4e
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_40

    :goto_41
    invoke-interface {v4, v1, v2}, LZw1;->setGestureEnabled(Landroid/view/View;Z)V

    goto :goto_46

    :pswitch_37
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setTopScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_46

    :pswitch_38
    check-cast v4, LZw1;

    if-nez v3, :cond_4f

    :goto_42
    move/from16 v2, v27

    goto :goto_43

    :cond_4f
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_42

    :goto_43
    invoke-interface {v4, v1, v2}, LZw1;->setHomeIndicatorHidden(Landroid/view/View;Z)V

    goto :goto_46

    :pswitch_39
    check-cast v4, LZw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LZw1;->setBottomScrollEdgeEffect(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_46

    :pswitch_3a
    check-cast v4, LZw1;

    if-nez v3, :cond_50

    :goto_44
    move/from16 v2, v27

    goto :goto_45

    :cond_50
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_44

    :goto_45
    invoke-interface {v4, v1, v2}, LZw1;->setSynchronousShadowStateUpdatesEnabled(Landroid/view/View;Z)V

    :goto_46
    return-void

    :pswitch_3b
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "insetType"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_52

    const-string v5, "edges"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_51

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_47

    :cond_51
    check-cast v4, LYw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, LYw1;->setEdges(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_47

    :cond_52
    check-cast v4, LYw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LYw1;->setInsetType(Landroid/view/View;Ljava/lang/String;)V

    :goto_47
    return-void

    :pswitch_3c
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_3

    :goto_48
    move/from16 v24, v25

    goto :goto_49

    :sswitch_2f
    const-string v5, "disabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_55

    goto :goto_48

    :sswitch_30
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_53

    goto :goto_48

    :cond_53
    move/from16 v24, v26

    goto :goto_49

    :sswitch_31
    const-string v5, "size"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_54

    goto :goto_48

    :cond_54
    move/from16 v24, v27

    :cond_55
    :goto_49
    packed-switch v24, :pswitch_data_4

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_4e

    :pswitch_3d
    check-cast v4, LUw1;

    if-nez v3, :cond_56

    :goto_4a
    move/from16 v2, v27

    goto :goto_4b

    :cond_56
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_4a

    :goto_4b
    invoke-interface {v4, v1, v2}, LUw1;->setDisabled(Landroid/view/View;Z)V

    goto :goto_4e

    :pswitch_3e
    check-cast v4, LUw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LUw1;->setColor(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_4e

    :pswitch_3f
    check-cast v4, LUw1;

    if-nez v3, :cond_57

    :goto_4c
    move/from16 v2, v27

    goto :goto_4d

    :cond_57
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_4c

    :goto_4d
    invoke-interface {v4, v1, v2}, LUw1;->setSize(Landroid/view/View;I)V

    :goto_4e
    return-void

    :pswitch_40
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "unstable_forceActive"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_58

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_51

    :cond_58
    iget-object v2, v0, LA;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/BaseViewManager;

    check-cast v2, LRw1;

    if-nez v3, :cond_59

    :goto_4f
    move/from16 v3, v27

    goto :goto_50

    :cond_59
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_4f

    :goto_50
    invoke-interface {v2, v1, v3}, LRw1;->setUnstable_forceActive(Landroid/view/View;Z)V

    :goto_51
    return-void

    :pswitch_41
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_4

    :goto_52
    move/from16 v15, v25

    goto/16 :goto_53

    :sswitch_32
    const-string v5, "foreground"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_64

    goto :goto_52

    :sswitch_33
    const-string v5, "borderless"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5a

    goto :goto_52

    :cond_5a
    move/from16 v15, v16

    goto/16 :goto_53

    :sswitch_34
    const-string v5, "exclusive"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5b

    goto :goto_52

    :cond_5b
    move/from16 v15, v17

    goto/16 :goto_53

    :sswitch_35
    const-string v5, "touchSoundDisabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5c

    goto :goto_52

    :cond_5c
    move/from16 v15, v18

    goto :goto_53

    :sswitch_36
    const-string v5, "borderWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5d

    goto :goto_52

    :cond_5d
    move/from16 v15, v20

    goto :goto_53

    :sswitch_37
    const-string v5, "borderStyle"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5e

    goto :goto_52

    :cond_5e
    move/from16 v15, v21

    goto :goto_53

    :sswitch_38
    const-string v5, "borderColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5f

    goto :goto_52

    :cond_5f
    move/from16 v15, v22

    goto :goto_53

    :sswitch_39
    const-string v5, "pointerEvents"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_60

    goto :goto_52

    :cond_60
    move/from16 v15, v23

    goto :goto_53

    :sswitch_3a
    const-string v5, "rippleColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_61

    goto :goto_52

    :cond_61
    move/from16 v15, v24

    goto :goto_53

    :sswitch_3b
    const-string v5, "enabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_62

    goto :goto_52

    :cond_62
    move/from16 v15, v26

    goto :goto_53

    :sswitch_3c
    const-string v5, "rippleRadius"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_63

    goto/16 :goto_52

    :cond_63
    move/from16 v15, v27

    :cond_64
    :goto_53
    packed-switch v15, :pswitch_data_5

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_62

    :pswitch_42
    check-cast v4, LCw1;

    if-nez v3, :cond_65

    :goto_54
    move/from16 v2, v27

    goto :goto_55

    :cond_65
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_54

    :goto_55
    invoke-interface {v4, v1, v2}, LCw1;->setForeground(Landroid/view/View;Z)V

    goto/16 :goto_62

    :pswitch_43
    check-cast v4, LCw1;

    if-nez v3, :cond_66

    :goto_56
    move/from16 v2, v27

    goto :goto_57

    :cond_66
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_56

    :goto_57
    invoke-interface {v4, v1, v2}, LCw1;->setBorderless(Landroid/view/View;Z)V

    goto/16 :goto_62

    :pswitch_44
    check-cast v4, LCw1;

    if-nez v3, :cond_67

    :goto_58
    move/from16 v2, v26

    goto :goto_59

    :cond_67
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_58

    :goto_59
    invoke-interface {v4, v1, v2}, LCw1;->setExclusive(Landroid/view/View;Z)V

    goto/16 :goto_62

    :pswitch_45
    check-cast v4, LCw1;

    if-nez v3, :cond_68

    :goto_5a
    move/from16 v2, v27

    goto :goto_5b

    :cond_68
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_5a

    :goto_5b
    invoke-interface {v4, v1, v2}, LCw1;->setTouchSoundDisabled(Landroid/view/View;Z)V

    goto/16 :goto_62

    :pswitch_46
    check-cast v4, LCw1;

    if-nez v3, :cond_69

    const/4 v2, 0x0

    goto :goto_5c

    :cond_69
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v2

    :goto_5c
    invoke-interface {v4, v1, v2}, LCw1;->setBorderWidth(Landroid/view/View;F)V

    goto :goto_62

    :pswitch_47
    check-cast v4, LCw1;

    if-nez v3, :cond_6a

    const-string v2, "solid"

    goto :goto_5d

    :cond_6a
    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    :goto_5d
    invoke-interface {v4, v1, v2}, LCw1;->setBorderStyle(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_62

    :pswitch_48
    check-cast v4, LCw1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LCw1;->setBorderColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_62

    :pswitch_49
    check-cast v4, LCw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LCw1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_62

    :pswitch_4a
    check-cast v4, LCw1;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LCw1;->setRippleColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_62

    :pswitch_4b
    check-cast v4, LCw1;

    if-nez v3, :cond_6b

    :goto_5e
    move/from16 v2, v26

    goto :goto_5f

    :cond_6b
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_5e

    :goto_5f
    invoke-interface {v4, v1, v2}, LCw1;->setEnabled(Landroid/view/View;Z)V

    goto :goto_62

    :pswitch_4c
    check-cast v4, LCw1;

    if-nez v3, :cond_6c

    :goto_60
    move/from16 v2, v27

    goto :goto_61

    :cond_6c
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_60

    :goto_61
    invoke-interface {v4, v1, v2}, LCw1;->setRippleRadius(Landroid/view/View;I)V

    :goto_62
    return-void

    :pswitch_4d
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v28

    sparse-switch v28, :sswitch_data_5

    :goto_63
    move/from16 v5, v25

    goto/16 :goto_64

    :sswitch_3d
    const-string v5, "contentInsetAdjustmentBehavior"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6d

    goto :goto_63

    :cond_6d
    const/16 v5, 0x4e

    goto/16 :goto_64

    :sswitch_3e
    const-string v5, "decelerationRate"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6e

    goto :goto_63

    :cond_6e
    const/16 v5, 0x4d

    goto/16 :goto_64

    :sswitch_3f
    const-string v5, "scalesPageToFit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6f

    goto :goto_63

    :cond_6f
    const/16 v5, 0x4c

    goto/16 :goto_64

    :sswitch_40
    const-string v5, "showsHorizontalScrollIndicator"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_70

    goto :goto_63

    :cond_70
    const/16 v5, 0x4b

    goto/16 :goto_64

    :sswitch_41
    const-string v5, "automaticallyAdjustsScrollIndicatorInsets"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_71

    goto :goto_63

    :cond_71
    const/16 v5, 0x4a

    goto/16 :goto_64

    :sswitch_42
    const-string v5, "suppressMenuItems"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_72

    goto :goto_63

    :cond_72
    const/16 v5, 0x49

    goto/16 :goto_64

    :sswitch_43
    const-string v5, "androidLayerType"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_73

    goto :goto_63

    :cond_73
    const/16 v5, 0x48

    goto/16 :goto_64

    :sswitch_44
    const-string v5, "autoManageStatusBarEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_74

    goto :goto_63

    :cond_74
    const/16 v5, 0x47

    goto/16 :goto_64

    :sswitch_45
    const-string v5, "thirdPartyCookiesEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_75

    goto :goto_63

    :cond_75
    const/16 v5, 0x46

    goto/16 :goto_64

    :sswitch_46
    const-string v5, "mediaPlaybackRequiresUserAction"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_76

    goto/16 :goto_63

    :cond_76
    const/16 v5, 0x45

    goto/16 :goto_64

    :sswitch_47
    const-string v5, "enableApplePay"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_77

    goto/16 :goto_63

    :cond_77
    const/16 v5, 0x44

    goto/16 :goto_64

    :sswitch_48
    const-string v5, "basicAuthCredential"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_78

    goto/16 :goto_63

    :cond_78
    const/16 v5, 0x43

    goto/16 :goto_64

    :sswitch_49
    const-string v5, "downloadingMessage"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_79

    goto/16 :goto_63

    :cond_79
    const/16 v5, 0x42

    goto/16 :goto_64

    :sswitch_4a
    const-string v5, "geolocationEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7a

    goto/16 :goto_63

    :cond_7a
    const/16 v5, 0x41

    goto/16 :goto_64

    :sswitch_4b
    const-string v5, "fraudulentWebsiteWarningEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7b

    goto/16 :goto_63

    :cond_7b
    const/16 v5, 0x40

    goto/16 :goto_64

    :sswitch_4c
    const-string v5, "refreshControlLightMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7c

    goto/16 :goto_63

    :cond_7c
    const/16 v5, 0x3f

    goto/16 :goto_64

    :sswitch_4d
    const-string v5, "pullToRefreshEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7d

    goto/16 :goto_63

    :cond_7d
    const/16 v5, 0x3e

    goto/16 :goto_64

    :sswitch_4e
    const-string v5, "setBuiltInZoomControls"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7e

    goto/16 :goto_63

    :cond_7e
    const/16 v5, 0x3d

    goto/16 :goto_64

    :sswitch_4f
    const-string v5, "limitsNavigationsToAppBoundDomains"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7f

    goto/16 :goto_63

    :cond_7f
    const/16 v5, 0x3c

    goto/16 :goto_64

    :sswitch_50
    const-string v5, "allowFileAccess"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_80

    goto/16 :goto_63

    :cond_80
    const/16 v5, 0x3b

    goto/16 :goto_64

    :sswitch_51
    const-string v5, "allowsAirPlayForMediaPlayback"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_81

    goto/16 :goto_63

    :cond_81
    const/16 v5, 0x3a

    goto/16 :goto_64

    :sswitch_52
    const-string v5, "allowsBackForwardNavigationGestures"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_82

    goto/16 :goto_63

    :cond_82
    const/16 v5, 0x39

    goto/16 :goto_64

    :sswitch_53
    const-string v5, "contentInset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_83

    goto/16 :goto_63

    :cond_83
    const/16 v5, 0x38

    goto/16 :goto_64

    :sswitch_54
    const-string v5, "mixedContentMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_84

    goto/16 :goto_63

    :cond_84
    const/16 v5, 0x37

    goto/16 :goto_64

    :sswitch_55
    const-string v5, "applicationNameForUserAgent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_85

    goto/16 :goto_63

    :cond_85
    const/16 v5, 0x36

    goto/16 :goto_64

    :sswitch_56
    const-string v5, "injectedJavaScriptObject"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_86

    goto/16 :goto_63

    :cond_86
    const/16 v5, 0x35

    goto/16 :goto_64

    :sswitch_57
    const-string v5, "webviewDebuggingEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_87

    goto/16 :goto_63

    :cond_87
    const/16 v5, 0x34

    goto/16 :goto_64

    :sswitch_58
    const-string v5, "injectedJavaScriptForMainFrameOnly"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_88

    goto/16 :goto_63

    :cond_88
    const/16 v5, 0x33

    goto/16 :goto_64

    :sswitch_59
    const-string v5, "cacheEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_89

    goto/16 :goto_63

    :cond_89
    const/16 v5, 0x32

    goto/16 :goto_64

    :sswitch_5a
    const-string v5, "allowsInlineMediaPlayback"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8a

    goto/16 :goto_63

    :cond_8a
    const/16 v5, 0x31

    goto/16 :goto_64

    :sswitch_5b
    const-string v5, "userAgent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8b

    goto/16 :goto_63

    :cond_8b
    const/16 v5, 0x30

    goto/16 :goto_64

    :sswitch_5c
    const-string v5, "automaticallyAdjustContentInsets"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8c

    goto/16 :goto_63

    :cond_8c
    const/16 v5, 0x2f

    goto/16 :goto_64

    :sswitch_5d
    const-string v5, "injectedJavaScript"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8d

    goto/16 :goto_63

    :cond_8d
    const/16 v5, 0x2e

    goto/16 :goto_64

    :sswitch_5e
    const-string v5, "lackPermissionToDownloadMessage"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8e

    goto/16 :goto_63

    :cond_8e
    const/16 v5, 0x2d

    goto/16 :goto_64

    :sswitch_5f
    const-string v5, "setSupportMultipleWindows"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8f

    goto/16 :goto_63

    :cond_8f
    const/16 v5, 0x2c

    goto/16 :goto_64

    :sswitch_60
    const-string v5, "bounces"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_90

    goto/16 :goto_63

    :cond_90
    const/16 v5, 0x2b

    goto/16 :goto_64

    :sswitch_61
    const-string v5, "hasOnScroll"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_91

    goto/16 :goto_63

    :cond_91
    const/16 v5, 0x2a

    goto/16 :goto_64

    :sswitch_62
    const-string v5, "injectedJavaScriptBeforeContentLoadedForMainFrameOnly"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_92

    goto/16 :goto_63

    :cond_92
    const/16 v5, 0x29

    goto/16 :goto_64

    :sswitch_63
    const-string v5, "nestedScrollEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_93

    goto/16 :goto_63

    :cond_93
    const/16 v5, 0x28

    goto/16 :goto_64

    :sswitch_64
    const-string v5, "allowsFullscreenVideo"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_94

    goto/16 :goto_63

    :cond_94
    const/16 v5, 0x27

    goto/16 :goto_64

    :sswitch_65
    const-string v5, "setDisplayZoomControls"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_95

    goto/16 :goto_63

    :cond_95
    const/16 v5, 0x26

    goto/16 :goto_64

    :sswitch_66
    const-string v5, "javaScriptCanOpenWindowsAutomatically"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_96

    goto/16 :goto_63

    :cond_96
    const/16 v5, 0x25

    goto/16 :goto_64

    :sswitch_67
    const-string v5, "hasOnOpenWindowEvent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_97

    goto/16 :goto_63

    :cond_97
    const/16 v5, 0x24

    goto/16 :goto_64

    :sswitch_68
    const-string v5, "messagingModuleName"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_98

    goto/16 :goto_63

    :cond_98
    const/16 v5, 0x23

    goto/16 :goto_64

    :sswitch_69
    const-string v5, "contentMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_99

    goto/16 :goto_63

    :cond_99
    const/16 v5, 0x22

    goto/16 :goto_64

    :sswitch_6a
    const-string v5, "pagingEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9a

    goto/16 :goto_63

    :cond_9a
    const/16 v5, 0x21

    goto/16 :goto_64

    :sswitch_6b
    const-string v5, "cacheMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9b

    goto/16 :goto_63

    :cond_9b
    const/16 v5, 0x20

    goto/16 :goto_64

    :sswitch_6c
    const-string v5, "hasOnFileDownload"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9c

    goto/16 :goto_63

    :cond_9c
    const/16 v5, 0x1f

    goto/16 :goto_64

    :sswitch_6d
    const-string v5, "newSource"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9d

    goto/16 :goto_63

    :cond_9d
    const/16 v5, 0x1e

    goto/16 :goto_64

    :sswitch_6e
    const-string v5, "mediaCapturePermissionGrantType"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9e

    goto/16 :goto_63

    :cond_9e
    const/16 v5, 0x1d

    goto/16 :goto_64

    :sswitch_6f
    const-string v5, "allowUniversalAccessFromFileURLs"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9f

    goto/16 :goto_63

    :cond_9f
    const/16 v5, 0x1c

    goto/16 :goto_64

    :sswitch_70
    const-string v5, "hideKeyboardAccessoryView"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a0

    goto/16 :goto_63

    :cond_a0
    const/16 v5, 0x1b

    goto/16 :goto_64

    :sswitch_71
    const-string v5, "minimumFontSize"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a1

    goto/16 :goto_63

    :cond_a1
    const/16 v5, 0x1a

    goto/16 :goto_64

    :sswitch_72
    const-string v5, "forceDarkOn"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a2

    goto/16 :goto_63

    :cond_a2
    const/16 v5, 0x19

    goto/16 :goto_64

    :sswitch_73
    const-string v5, "showsVerticalScrollIndicator"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a3

    goto/16 :goto_63

    :cond_a3
    const/16 v5, 0x18

    goto/16 :goto_64

    :sswitch_74
    const-string v5, "textZoom"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a4

    goto/16 :goto_63

    :cond_a4
    const/16 v5, 0x17

    goto/16 :goto_64

    :sswitch_75
    const-string v5, "useSharedProcessPool"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a5

    goto/16 :goto_63

    :cond_a5
    const/16 v5, 0x16

    goto/16 :goto_64

    :sswitch_76
    const-string v5, "allowsLinkPreview"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a6

    goto/16 :goto_63

    :cond_a6
    const/16 v5, 0x15

    goto/16 :goto_64

    :sswitch_77
    const-string v5, "domStorageEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a7

    goto/16 :goto_63

    :cond_a7
    const/16 v5, 0x14

    goto/16 :goto_64

    :sswitch_78
    const-string v5, "keyboardDisplayRequiresUserAction"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a8

    goto/16 :goto_63

    :cond_a8
    const/16 v5, 0x13

    goto/16 :goto_64

    :sswitch_79
    const-string v6, "scrollEnabled"

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_bb

    goto/16 :goto_63

    :sswitch_7a
    const-string v5, "overScrollMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a9

    goto/16 :goto_63

    :cond_a9
    move v5, v6

    goto/16 :goto_64

    :sswitch_7b
    const-string v5, "allowingReadAccessToURL"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_aa

    goto/16 :goto_63

    :cond_aa
    move v5, v7

    goto/16 :goto_64

    :sswitch_7c
    const-string v5, "incognito"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ab

    goto/16 :goto_63

    :cond_ab
    move v5, v8

    goto/16 :goto_64

    :sswitch_7d
    const-string v5, "removeIosKeyboardObserver"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ac

    goto/16 :goto_63

    :cond_ac
    move v5, v9

    goto/16 :goto_64

    :sswitch_7e
    const-string v5, "menuItems"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ad

    goto/16 :goto_63

    :cond_ad
    move v5, v10

    goto/16 :goto_64

    :sswitch_7f
    const-string v5, "dataDetectorTypes"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ae

    goto/16 :goto_63

    :cond_ae
    move v5, v11

    goto/16 :goto_64

    :sswitch_80
    const-string v5, "indicatorStyle"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_af

    goto/16 :goto_63

    :cond_af
    move v5, v12

    goto/16 :goto_64

    :sswitch_81
    const-string v5, "messagingEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b0

    goto/16 :goto_63

    :cond_b0
    move v5, v15

    goto/16 :goto_64

    :sswitch_82
    const-string v5, "javaScriptEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b1

    goto/16 :goto_63

    :cond_b1
    move/from16 v5, v16

    goto/16 :goto_64

    :sswitch_83
    const-string v5, "directionalLockEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b2

    goto/16 :goto_63

    :cond_b2
    move/from16 v5, v17

    goto/16 :goto_64

    :sswitch_84
    const-string v5, "injectedJavaScriptBeforeContentLoaded"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b3

    goto/16 :goto_63

    :cond_b3
    move/from16 v5, v18

    goto :goto_64

    :sswitch_85
    const-string v5, "paymentRequestEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b4

    goto/16 :goto_63

    :cond_b4
    move/from16 v5, v20

    goto :goto_64

    :sswitch_86
    const-string v5, "textInteractionEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b5

    goto/16 :goto_63

    :cond_b5
    move/from16 v5, v21

    goto :goto_64

    :sswitch_87
    const-string v5, "saveFormDataDisabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b6

    goto/16 :goto_63

    :cond_b6
    move/from16 v5, v22

    goto :goto_64

    :sswitch_88
    const-string v5, "allowsProtectedMedia"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b7

    goto/16 :goto_63

    :cond_b7
    move/from16 v5, v23

    goto :goto_64

    :sswitch_89
    const-string v5, "allowsPictureInPictureMediaPlayback"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b8

    goto/16 :goto_63

    :cond_b8
    move/from16 v5, v24

    goto :goto_64

    :sswitch_8a
    const-string v5, "sharedCookiesEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b9

    goto/16 :goto_63

    :cond_b9
    move/from16 v5, v26

    goto :goto_64

    :sswitch_8b
    const-string v5, "allowFileAccessFromFileURLs"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ba

    goto/16 :goto_63

    :cond_ba
    move/from16 v5, v27

    :cond_bb
    :goto_64
    packed-switch v5, :pswitch_data_6

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_e8

    :pswitch_4e
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setContentInsetAdjustmentBehavior(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_4f
    check-cast v4, Lvw1;

    if-nez v3, :cond_bc

    goto :goto_65

    :cond_bc
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    :goto_65
    invoke-interface {v4, v1, v13, v14}, Lvw1;->setDecelerationRate(Landroid/view/View;D)V

    goto/16 :goto_e8

    :pswitch_50
    check-cast v4, Lvw1;

    if-nez v3, :cond_bd

    :goto_66
    move/from16 v2, v26

    goto :goto_67

    :cond_bd
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_66

    :goto_67
    invoke-interface {v4, v1, v2}, Lvw1;->setScalesPageToFit(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_51
    check-cast v4, Lvw1;

    if-nez v3, :cond_be

    :goto_68
    move/from16 v2, v26

    goto :goto_69

    :cond_be
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_68

    :goto_69
    invoke-interface {v4, v1, v2}, Lvw1;->setShowsHorizontalScrollIndicator(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_52
    check-cast v4, Lvw1;

    if-nez v3, :cond_bf

    :goto_6a
    move/from16 v2, v27

    goto :goto_6b

    :cond_bf
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_6a

    :goto_6b
    invoke-interface {v4, v1, v2}, Lvw1;->setAutomaticallyAdjustsScrollIndicatorInsets(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_53
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lvw1;->setSuppressMenuItems(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_e8

    :pswitch_54
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setAndroidLayerType(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_55
    check-cast v4, Lvw1;

    if-nez v3, :cond_c0

    :goto_6c
    move/from16 v2, v26

    goto :goto_6d

    :cond_c0
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_6c

    :goto_6d
    invoke-interface {v4, v1, v2}, Lvw1;->setAutoManageStatusBarEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_56
    check-cast v4, Lvw1;

    if-nez v3, :cond_c1

    :goto_6e
    move/from16 v2, v26

    goto :goto_6f

    :cond_c1
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_6e

    :goto_6f
    invoke-interface {v4, v1, v2}, Lvw1;->setThirdPartyCookiesEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_57
    check-cast v4, Lvw1;

    if-nez v3, :cond_c2

    :goto_70
    move/from16 v2, v26

    goto :goto_71

    :cond_c2
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_70

    :goto_71
    invoke-interface {v4, v1, v2}, Lvw1;->setMediaPlaybackRequiresUserAction(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_58
    check-cast v4, Lvw1;

    if-nez v3, :cond_c3

    :goto_72
    move/from16 v2, v27

    goto :goto_73

    :cond_c3
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_72

    :goto_73
    invoke-interface {v4, v1, v2}, Lvw1;->setEnableApplePay(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_59
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, Lvw1;->setBasicAuthCredential(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_e8

    :pswitch_5a
    check-cast v4, Lvw1;

    if-nez v3, :cond_c4

    :goto_74
    move-object/from16 v2, v19

    goto :goto_75

    :cond_c4
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_74

    :goto_75
    invoke-interface {v4, v1, v2}, Lvw1;->setDownloadingMessage(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_5b
    check-cast v4, Lvw1;

    if-nez v3, :cond_c5

    :goto_76
    move/from16 v2, v27

    goto :goto_77

    :cond_c5
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_76

    :goto_77
    invoke-interface {v4, v1, v2}, Lvw1;->setGeolocationEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_5c
    check-cast v4, Lvw1;

    if-nez v3, :cond_c6

    :goto_78
    move/from16 v2, v26

    goto :goto_79

    :cond_c6
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_78

    :goto_79
    invoke-interface {v4, v1, v2}, Lvw1;->setFraudulentWebsiteWarningEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_5d
    check-cast v4, Lvw1;

    if-nez v3, :cond_c7

    :goto_7a
    move/from16 v2, v27

    goto :goto_7b

    :cond_c7
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_7a

    :goto_7b
    invoke-interface {v4, v1, v2}, Lvw1;->setRefreshControlLightMode(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_5e
    check-cast v4, Lvw1;

    if-nez v3, :cond_c8

    :goto_7c
    move/from16 v2, v27

    goto :goto_7d

    :cond_c8
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_7c

    :goto_7d
    invoke-interface {v4, v1, v2}, Lvw1;->setPullToRefreshEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_5f
    check-cast v4, Lvw1;

    if-nez v3, :cond_c9

    :goto_7e
    move/from16 v2, v26

    goto :goto_7f

    :cond_c9
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_7e

    :goto_7f
    invoke-interface {v4, v1, v2}, Lvw1;->setSetBuiltInZoomControls(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_60
    check-cast v4, Lvw1;

    if-nez v3, :cond_ca

    :goto_80
    move/from16 v2, v27

    goto :goto_81

    :cond_ca
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_80

    :goto_81
    invoke-interface {v4, v1, v2}, Lvw1;->setLimitsNavigationsToAppBoundDomains(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_61
    check-cast v4, Lvw1;

    if-nez v3, :cond_cb

    :goto_82
    move/from16 v2, v27

    goto :goto_83

    :cond_cb
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_82

    :goto_83
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowFileAccess(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_62
    check-cast v4, Lvw1;

    if-nez v3, :cond_cc

    :goto_84
    move/from16 v2, v27

    goto :goto_85

    :cond_cc
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_84

    :goto_85
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsAirPlayForMediaPlayback(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_63
    check-cast v4, Lvw1;

    if-nez v3, :cond_cd

    :goto_86
    move/from16 v2, v27

    goto :goto_87

    :cond_cd
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_86

    :goto_87
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsBackForwardNavigationGestures(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_64
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, Lvw1;->setContentInset(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_e8

    :pswitch_65
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setMixedContentMode(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_66
    check-cast v4, Lvw1;

    if-nez v3, :cond_ce

    :goto_88
    move-object/from16 v2, v19

    goto :goto_89

    :cond_ce
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_88

    :goto_89
    invoke-interface {v4, v1, v2}, Lvw1;->setApplicationNameForUserAgent(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_67
    check-cast v4, Lvw1;

    if-nez v3, :cond_cf

    :goto_8a
    move-object/from16 v2, v19

    goto :goto_8b

    :cond_cf
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_8a

    :goto_8b
    invoke-interface {v4, v1, v2}, Lvw1;->setInjectedJavaScriptObject(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_68
    check-cast v4, Lvw1;

    if-nez v3, :cond_d0

    :goto_8c
    move/from16 v2, v27

    goto :goto_8d

    :cond_d0
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_8c

    :goto_8d
    invoke-interface {v4, v1, v2}, Lvw1;->setWebviewDebuggingEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_69
    check-cast v4, Lvw1;

    if-nez v3, :cond_d1

    :goto_8e
    move/from16 v2, v26

    goto :goto_8f

    :cond_d1
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_8e

    :goto_8f
    invoke-interface {v4, v1, v2}, Lvw1;->setInjectedJavaScriptForMainFrameOnly(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_6a
    check-cast v4, Lvw1;

    if-nez v3, :cond_d2

    :goto_90
    move/from16 v2, v26

    goto :goto_91

    :cond_d2
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_90

    :goto_91
    invoke-interface {v4, v1, v2}, Lvw1;->setCacheEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_6b
    check-cast v4, Lvw1;

    if-nez v3, :cond_d3

    :goto_92
    move/from16 v2, v27

    goto :goto_93

    :cond_d3
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_92

    :goto_93
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsInlineMediaPlayback(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_6c
    check-cast v4, Lvw1;

    if-nez v3, :cond_d4

    :goto_94
    move-object/from16 v2, v19

    goto :goto_95

    :cond_d4
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_94

    :goto_95
    invoke-interface {v4, v1, v2}, Lvw1;->setUserAgent(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_6d
    check-cast v4, Lvw1;

    if-nez v3, :cond_d5

    :goto_96
    move/from16 v2, v26

    goto :goto_97

    :cond_d5
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_96

    :goto_97
    invoke-interface {v4, v1, v2}, Lvw1;->setAutomaticallyAdjustContentInsets(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_6e
    check-cast v4, Lvw1;

    if-nez v3, :cond_d6

    :goto_98
    move-object/from16 v2, v19

    goto :goto_99

    :cond_d6
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_98

    :goto_99
    invoke-interface {v4, v1, v2}, Lvw1;->setInjectedJavaScript(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_6f
    check-cast v4, Lvw1;

    if-nez v3, :cond_d7

    :goto_9a
    move-object/from16 v2, v19

    goto :goto_9b

    :cond_d7
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_9a

    :goto_9b
    invoke-interface {v4, v1, v2}, Lvw1;->setLackPermissionToDownloadMessage(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_70
    check-cast v4, Lvw1;

    if-nez v3, :cond_d8

    :goto_9c
    move/from16 v2, v26

    goto :goto_9d

    :cond_d8
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_9c

    :goto_9d
    invoke-interface {v4, v1, v2}, Lvw1;->setSetSupportMultipleWindows(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_71
    check-cast v4, Lvw1;

    if-nez v3, :cond_d9

    :goto_9e
    move/from16 v2, v26

    goto :goto_9f

    :cond_d9
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_9e

    :goto_9f
    invoke-interface {v4, v1, v2}, Lvw1;->setBounces(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_72
    check-cast v4, Lvw1;

    if-nez v3, :cond_da

    :goto_a0
    move/from16 v2, v27

    goto :goto_a1

    :cond_da
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_a0

    :goto_a1
    invoke-interface {v4, v1, v2}, Lvw1;->setHasOnScroll(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_73
    check-cast v4, Lvw1;

    if-nez v3, :cond_db

    :goto_a2
    move/from16 v2, v26

    goto :goto_a3

    :cond_db
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_a2

    :goto_a3
    invoke-interface {v4, v1, v2}, Lvw1;->setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_74
    check-cast v4, Lvw1;

    if-nez v3, :cond_dc

    :goto_a4
    move/from16 v2, v27

    goto :goto_a5

    :cond_dc
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_a4

    :goto_a5
    invoke-interface {v4, v1, v2}, Lvw1;->setNestedScrollEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_75
    check-cast v4, Lvw1;

    if-nez v3, :cond_dd

    :goto_a6
    move/from16 v2, v27

    goto :goto_a7

    :cond_dd
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_a6

    :goto_a7
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsFullscreenVideo(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_76
    check-cast v4, Lvw1;

    if-nez v3, :cond_de

    :goto_a8
    move/from16 v2, v27

    goto :goto_a9

    :cond_de
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_a8

    :goto_a9
    invoke-interface {v4, v1, v2}, Lvw1;->setSetDisplayZoomControls(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_77
    check-cast v4, Lvw1;

    if-nez v3, :cond_df

    :goto_aa
    move/from16 v2, v27

    goto :goto_ab

    :cond_df
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_aa

    :goto_ab
    invoke-interface {v4, v1, v2}, Lvw1;->setJavaScriptCanOpenWindowsAutomatically(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_78
    check-cast v4, Lvw1;

    if-nez v3, :cond_e0

    :goto_ac
    move/from16 v2, v27

    goto :goto_ad

    :cond_e0
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_ac

    :goto_ad
    invoke-interface {v4, v1, v2}, Lvw1;->setHasOnOpenWindowEvent(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_79
    check-cast v4, Lvw1;

    if-nez v3, :cond_e1

    :goto_ae
    move-object/from16 v2, v19

    goto :goto_af

    :cond_e1
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_ae

    :goto_af
    invoke-interface {v4, v1, v2}, Lvw1;->setMessagingModuleName(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_7a
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setContentMode(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_7b
    check-cast v4, Lvw1;

    if-nez v3, :cond_e2

    :goto_b0
    move/from16 v2, v27

    goto :goto_b1

    :cond_e2
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_b0

    :goto_b1
    invoke-interface {v4, v1, v2}, Lvw1;->setPagingEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_7c
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setCacheMode(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_7d
    check-cast v4, Lvw1;

    if-nez v3, :cond_e3

    :goto_b2
    move/from16 v2, v27

    goto :goto_b3

    :cond_e3
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_b2

    :goto_b3
    invoke-interface {v4, v1, v2}, Lvw1;->setHasOnFileDownload(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_7e
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, Lvw1;->setNewSource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_e8

    :pswitch_7f
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setMediaCapturePermissionGrantType(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_80
    check-cast v4, Lvw1;

    if-nez v3, :cond_e4

    :goto_b4
    move/from16 v2, v27

    goto :goto_b5

    :cond_e4
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_b4

    :goto_b5
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowUniversalAccessFromFileURLs(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_81
    check-cast v4, Lvw1;

    if-nez v3, :cond_e5

    :goto_b6
    move/from16 v2, v27

    goto :goto_b7

    :cond_e5
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_b6

    :goto_b7
    invoke-interface {v4, v1, v2}, Lvw1;->setHideKeyboardAccessoryView(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_82
    check-cast v4, Lvw1;

    if-nez v3, :cond_e6

    :goto_b8
    move/from16 v2, v27

    goto :goto_b9

    :cond_e6
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_b8

    :goto_b9
    invoke-interface {v4, v1, v2}, Lvw1;->setMinimumFontSize(Landroid/view/View;I)V

    goto/16 :goto_e8

    :pswitch_83
    check-cast v4, Lvw1;

    if-nez v3, :cond_e7

    :goto_ba
    move/from16 v2, v27

    goto :goto_bb

    :cond_e7
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_ba

    :goto_bb
    invoke-interface {v4, v1, v2}, Lvw1;->setForceDarkOn(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_84
    check-cast v4, Lvw1;

    if-nez v3, :cond_e8

    :goto_bc
    move/from16 v2, v26

    goto :goto_bd

    :cond_e8
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_bc

    :goto_bd
    invoke-interface {v4, v1, v2}, Lvw1;->setShowsVerticalScrollIndicator(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_85
    check-cast v4, Lvw1;

    if-nez v3, :cond_e9

    :goto_be
    move/from16 v2, v27

    goto :goto_bf

    :cond_e9
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_be

    :goto_bf
    invoke-interface {v4, v1, v2}, Lvw1;->setTextZoom(Landroid/view/View;I)V

    goto/16 :goto_e8

    :pswitch_86
    check-cast v4, Lvw1;

    if-nez v3, :cond_ea

    :goto_c0
    move/from16 v2, v26

    goto :goto_c1

    :cond_ea
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_c0

    :goto_c1
    invoke-interface {v4, v1, v2}, Lvw1;->setUseSharedProcessPool(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_87
    check-cast v4, Lvw1;

    if-nez v3, :cond_eb

    :goto_c2
    move/from16 v2, v26

    goto :goto_c3

    :cond_eb
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_c2

    :goto_c3
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsLinkPreview(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_88
    check-cast v4, Lvw1;

    if-nez v3, :cond_ec

    :goto_c4
    move/from16 v2, v27

    goto :goto_c5

    :cond_ec
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_c4

    :goto_c5
    invoke-interface {v4, v1, v2}, Lvw1;->setDomStorageEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_89
    check-cast v4, Lvw1;

    if-nez v3, :cond_ed

    :goto_c6
    move/from16 v2, v26

    goto :goto_c7

    :cond_ed
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_c6

    :goto_c7
    invoke-interface {v4, v1, v2}, Lvw1;->setKeyboardDisplayRequiresUserAction(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_8a
    check-cast v4, Lvw1;

    if-nez v3, :cond_ee

    :goto_c8
    move/from16 v2, v26

    goto :goto_c9

    :cond_ee
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_c8

    :goto_c9
    invoke-interface {v4, v1, v2}, Lvw1;->setScrollEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_8b
    check-cast v4, Lvw1;

    if-nez v3, :cond_ef

    :goto_ca
    move-object/from16 v2, v19

    goto :goto_cb

    :cond_ef
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_ca

    :goto_cb
    invoke-interface {v4, v1, v2}, Lvw1;->setOverScrollMode(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_8c
    check-cast v4, Lvw1;

    if-nez v3, :cond_f0

    :goto_cc
    move-object/from16 v2, v19

    goto :goto_cd

    :cond_f0
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_cc

    :goto_cd
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowingReadAccessToURL(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_8d
    check-cast v4, Lvw1;

    if-nez v3, :cond_f1

    :goto_ce
    move/from16 v2, v27

    goto :goto_cf

    :cond_f1
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_ce

    :goto_cf
    invoke-interface {v4, v1, v2}, Lvw1;->setIncognito(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_8e
    check-cast v4, Lvw1;

    if-nez v3, :cond_f2

    :goto_d0
    move/from16 v2, v27

    goto :goto_d1

    :cond_f2
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_d0

    :goto_d1
    invoke-interface {v4, v1, v2}, Lvw1;->setRemoveIosKeyboardObserver(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_8f
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lvw1;->setMenuItems(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_e8

    :pswitch_90
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lvw1;->setDataDetectorTypes(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_e8

    :pswitch_91
    check-cast v4, Lvw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lvw1;->setIndicatorStyle(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_92
    check-cast v4, Lvw1;

    if-nez v3, :cond_f3

    :goto_d2
    move/from16 v2, v27

    goto :goto_d3

    :cond_f3
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_d2

    :goto_d3
    invoke-interface {v4, v1, v2}, Lvw1;->setMessagingEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_93
    check-cast v4, Lvw1;

    if-nez v3, :cond_f4

    :goto_d4
    move/from16 v2, v26

    goto :goto_d5

    :cond_f4
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_d4

    :goto_d5
    invoke-interface {v4, v1, v2}, Lvw1;->setJavaScriptEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_94
    check-cast v4, Lvw1;

    if-nez v3, :cond_f5

    :goto_d6
    move/from16 v2, v26

    goto :goto_d7

    :cond_f5
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_d6

    :goto_d7
    invoke-interface {v4, v1, v2}, Lvw1;->setDirectionalLockEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_95
    check-cast v4, Lvw1;

    if-nez v3, :cond_f6

    :goto_d8
    move-object/from16 v2, v19

    goto :goto_d9

    :cond_f6
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_d8

    :goto_d9
    invoke-interface {v4, v1, v2}, Lvw1;->setInjectedJavaScriptBeforeContentLoaded(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_e8

    :pswitch_96
    check-cast v4, Lvw1;

    if-nez v3, :cond_f7

    :goto_da
    move/from16 v2, v27

    goto :goto_db

    :cond_f7
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_da

    :goto_db
    invoke-interface {v4, v1, v2}, Lvw1;->setPaymentRequestEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_97
    check-cast v4, Lvw1;

    if-nez v3, :cond_f8

    :goto_dc
    move/from16 v2, v26

    goto :goto_dd

    :cond_f8
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_dc

    :goto_dd
    invoke-interface {v4, v1, v2}, Lvw1;->setTextInteractionEnabled(Landroid/view/View;Z)V

    goto/16 :goto_e8

    :pswitch_98
    check-cast v4, Lvw1;

    if-nez v3, :cond_f9

    :goto_de
    move/from16 v2, v27

    goto :goto_df

    :cond_f9
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_de

    :goto_df
    invoke-interface {v4, v1, v2}, Lvw1;->setSaveFormDataDisabled(Landroid/view/View;Z)V

    goto :goto_e8

    :pswitch_99
    check-cast v4, Lvw1;

    if-nez v3, :cond_fa

    :goto_e0
    move/from16 v2, v27

    goto :goto_e1

    :cond_fa
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_e0

    :goto_e1
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsProtectedMedia(Landroid/view/View;Z)V

    goto :goto_e8

    :pswitch_9a
    check-cast v4, Lvw1;

    if-nez v3, :cond_fb

    :goto_e2
    move/from16 v2, v27

    goto :goto_e3

    :cond_fb
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_e2

    :goto_e3
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowsPictureInPictureMediaPlayback(Landroid/view/View;Z)V

    goto :goto_e8

    :pswitch_9b
    check-cast v4, Lvw1;

    if-nez v3, :cond_fc

    :goto_e4
    move/from16 v2, v27

    goto :goto_e5

    :cond_fc
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_e4

    :goto_e5
    invoke-interface {v4, v1, v2}, Lvw1;->setSharedCookiesEnabled(Landroid/view/View;Z)V

    goto :goto_e8

    :pswitch_9c
    check-cast v4, Lvw1;

    if-nez v3, :cond_fd

    :goto_e6
    move/from16 v2, v27

    goto :goto_e7

    :cond_fd
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_e6

    :goto_e7
    invoke-interface {v4, v1, v2}, Lvw1;->setAllowFileAccessFromFileURLs(Landroid/view/View;Z)V

    :goto_e8
    return-void

    :pswitch_9d
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_6

    :goto_e9
    move/from16 v17, v25

    goto/16 :goto_ea

    :sswitch_8c
    const-string v5, "initialPage"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_106

    goto :goto_e9

    :sswitch_8d
    const-string v5, "pageMargin"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_fe

    goto :goto_e9

    :cond_fe
    move/from16 v17, v18

    goto :goto_ea

    :sswitch_8e
    const-string v5, "overdrag"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ff

    goto :goto_e9

    :cond_ff
    move/from16 v17, v20

    goto :goto_ea

    :sswitch_8f
    const-string v5, "keyboardDismissMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_100

    goto :goto_e9

    :cond_100
    move/from16 v17, v21

    goto :goto_ea

    :sswitch_90
    const-string v5, "scrollEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_101

    goto :goto_e9

    :cond_101
    move/from16 v17, v22

    goto :goto_ea

    :sswitch_91
    const-string v5, "overScrollMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_102

    goto :goto_e9

    :cond_102
    move/from16 v17, v23

    goto :goto_ea

    :sswitch_92
    const-string v5, "orientation"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_103

    goto :goto_e9

    :cond_103
    move/from16 v17, v24

    goto :goto_ea

    :sswitch_93
    const-string v5, "offscreenPageLimit"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_104

    goto :goto_e9

    :cond_104
    move/from16 v17, v26

    goto :goto_ea

    :sswitch_94
    const-string v5, "layoutDirection"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_105

    goto :goto_e9

    :cond_105
    move/from16 v17, v27

    :cond_106
    :goto_ea
    packed-switch v17, :pswitch_data_7

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_f5

    :pswitch_9e
    check-cast v4, Ljw1;

    if-nez v3, :cond_107

    :goto_eb
    move/from16 v2, v27

    goto :goto_ec

    :cond_107
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_eb

    :goto_ec
    invoke-interface {v4, v1, v2}, Ljw1;->setInitialPage(Landroid/view/View;I)V

    goto/16 :goto_f5

    :pswitch_9f
    check-cast v4, Ljw1;

    if-nez v3, :cond_108

    :goto_ed
    move/from16 v2, v27

    goto :goto_ee

    :cond_108
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_ed

    :goto_ee
    invoke-interface {v4, v1, v2}, Ljw1;->setPageMargin(Landroid/view/View;I)V

    goto :goto_f5

    :pswitch_a0
    check-cast v4, Ljw1;

    if-nez v3, :cond_109

    :goto_ef
    move/from16 v2, v27

    goto :goto_f0

    :cond_109
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_ef

    :goto_f0
    invoke-interface {v4, v1, v2}, Ljw1;->setOverdrag(Landroid/view/View;Z)V

    goto :goto_f5

    :pswitch_a1
    check-cast v4, Ljw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Ljw1;->setKeyboardDismissMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f5

    :pswitch_a2
    check-cast v4, Ljw1;

    if-nez v3, :cond_10a

    :goto_f1
    move/from16 v2, v26

    goto :goto_f2

    :cond_10a
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_f1

    :goto_f2
    invoke-interface {v4, v1, v2}, Ljw1;->setScrollEnabled(Landroid/view/View;Z)V

    goto :goto_f5

    :pswitch_a3
    check-cast v4, Ljw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Ljw1;->setOverScrollMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f5

    :pswitch_a4
    check-cast v4, Ljw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Ljw1;->setOrientation(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_f5

    :pswitch_a5
    check-cast v4, Ljw1;

    if-nez v3, :cond_10b

    :goto_f3
    move/from16 v2, v27

    goto :goto_f4

    :cond_10b
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_f3

    :goto_f4
    invoke-interface {v4, v1, v2}, Ljw1;->setOffscreenPageLimit(Landroid/view/View;I)V

    goto :goto_f5

    :pswitch_a6
    check-cast v4, Ljw1;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Ljw1;->setLayoutDirection(Landroid/view/View;Ljava/lang/String;)V

    :goto_f5
    return-void

    :pswitch_a7
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_7

    :goto_f6
    move/from16 v15, v25

    goto/16 :goto_f7

    :sswitch_95
    const-string v5, "animationType"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_116

    goto :goto_f6

    :sswitch_96
    const-string v5, "hardwareAccelerated"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10c

    goto :goto_f6

    :cond_10c
    move/from16 v15, v16

    goto/16 :goto_f7

    :sswitch_97
    const-string v5, "navigationBarTranslucent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10d

    goto :goto_f6

    :cond_10d
    move/from16 v15, v17

    goto/16 :goto_f7

    :sswitch_98
    const-string v5, "visible"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10e

    goto :goto_f6

    :cond_10e
    move/from16 v15, v18

    goto :goto_f7

    :sswitch_99
    const-string v5, "animated"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10f

    goto :goto_f6

    :cond_10f
    move/from16 v15, v20

    goto :goto_f7

    :sswitch_9a
    const-string v5, "allowSwipeDismissal"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_110

    goto :goto_f6

    :cond_110
    move/from16 v15, v21

    goto :goto_f7

    :sswitch_9b
    const-string v5, "statusBarTranslucent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_111

    goto :goto_f6

    :cond_111
    move/from16 v15, v22

    goto :goto_f7

    :sswitch_9c
    const-string v5, "identifier"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_112

    goto :goto_f6

    :cond_112
    move/from16 v15, v23

    goto :goto_f7

    :sswitch_9d
    const-string v5, "transparent"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_113

    goto :goto_f6

    :cond_113
    move/from16 v15, v24

    goto :goto_f7

    :sswitch_9e
    const-string v5, "supportedOrientations"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_114

    goto :goto_f6

    :cond_114
    move/from16 v15, v26

    goto :goto_f7

    :sswitch_9f
    const-string v5, "presentationStyle"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_115

    goto/16 :goto_f6

    :cond_115
    move/from16 v15, v27

    :cond_116
    :goto_f7
    packed-switch v15, :pswitch_data_8

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_108

    :pswitch_a8
    check-cast v4, LK01;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LK01;->setAnimationType(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_108

    :pswitch_a9
    check-cast v4, LK01;

    if-nez v3, :cond_117

    :goto_f8
    move/from16 v2, v27

    goto :goto_f9

    :cond_117
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_f8

    :goto_f9
    invoke-interface {v4, v1, v2}, LK01;->setHardwareAccelerated(Landroid/view/View;Z)V

    goto/16 :goto_108

    :pswitch_aa
    check-cast v4, LK01;

    if-nez v3, :cond_118

    :goto_fa
    move/from16 v2, v27

    goto :goto_fb

    :cond_118
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_fa

    :goto_fb
    invoke-interface {v4, v1, v2}, LK01;->setNavigationBarTranslucent(Landroid/view/View;Z)V

    goto/16 :goto_108

    :pswitch_ab
    check-cast v4, LK01;

    if-nez v3, :cond_119

    :goto_fc
    move/from16 v2, v27

    goto :goto_fd

    :cond_119
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_fc

    :goto_fd
    invoke-interface {v4, v1, v2}, LK01;->setVisible(Landroid/view/View;Z)V

    goto/16 :goto_108

    :pswitch_ac
    check-cast v4, LK01;

    if-nez v3, :cond_11a

    :goto_fe
    move/from16 v2, v27

    goto :goto_ff

    :cond_11a
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_fe

    :goto_ff
    invoke-interface {v4, v1, v2}, LK01;->setAnimated(Landroid/view/View;Z)V

    goto/16 :goto_108

    :pswitch_ad
    check-cast v4, LK01;

    if-nez v3, :cond_11b

    :goto_100
    move/from16 v2, v27

    goto :goto_101

    :cond_11b
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_100

    :goto_101
    invoke-interface {v4, v1, v2}, LK01;->setAllowSwipeDismissal(Landroid/view/View;Z)V

    goto :goto_108

    :pswitch_ae
    check-cast v4, LK01;

    if-nez v3, :cond_11c

    :goto_102
    move/from16 v2, v27

    goto :goto_103

    :cond_11c
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_102

    :goto_103
    invoke-interface {v4, v1, v2}, LK01;->setStatusBarTranslucent(Landroid/view/View;Z)V

    goto :goto_108

    :pswitch_af
    check-cast v4, LK01;

    if-nez v3, :cond_11d

    :goto_104
    move/from16 v2, v27

    goto :goto_105

    :cond_11d
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->intValue()I

    move-result v27

    goto :goto_104

    :goto_105
    invoke-interface {v4, v1, v2}, LK01;->setIdentifier(Landroid/view/View;I)V

    goto :goto_108

    :pswitch_b0
    check-cast v4, LK01;

    if-nez v3, :cond_11e

    :goto_106
    move/from16 v2, v27

    goto :goto_107

    :cond_11e
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_106

    :goto_107
    invoke-interface {v4, v1, v2}, LK01;->setTransparent(Landroid/view/View;Z)V

    goto :goto_108

    :pswitch_b1
    check-cast v4, LK01;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LK01;->setSupportedOrientations(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_108

    :pswitch_b2
    check-cast v4, LK01;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LK01;->setPresentationStyle(Landroid/view/View;Ljava/lang/String;)V

    :goto_108
    return-void

    :pswitch_b3
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v28

    sparse-switch v28, :sswitch_data_8

    :goto_109
    move/from16 v5, v25

    goto/16 :goto_10a

    :sswitch_a0
    const-string v6, "enableMergePathsAndroidForKitKatAndAbove"

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_131

    goto :goto_109

    :sswitch_a1
    const-string v5, "resizeMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11f

    goto :goto_109

    :cond_11f
    move v5, v6

    goto/16 :goto_10a

    :sswitch_a2
    const-string v5, "autoPlay"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_120

    goto :goto_109

    :cond_120
    move v5, v7

    goto/16 :goto_10a

    :sswitch_a3
    const-string v5, "colorFilters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_121

    goto :goto_109

    :cond_121
    move v5, v8

    goto/16 :goto_10a

    :sswitch_a4
    const-string v5, "renderMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_122

    goto :goto_109

    :cond_122
    move v5, v9

    goto/16 :goto_10a

    :sswitch_a5
    const-string v5, "enableSafeModeAndroid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_123

    goto :goto_109

    :cond_123
    move v5, v10

    goto/16 :goto_10a

    :sswitch_a6
    const-string v5, "hardwareAccelerationAndroid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_124

    goto :goto_109

    :cond_124
    move v5, v11

    goto/16 :goto_10a

    :sswitch_a7
    const-string v5, "speed"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_125

    goto :goto_109

    :cond_125
    move v5, v12

    goto/16 :goto_10a

    :sswitch_a8
    const-string v5, "dummy"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_126

    goto :goto_109

    :cond_126
    move v5, v15

    goto/16 :goto_10a

    :sswitch_a9
    const-string v5, "loop"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_127

    goto :goto_109

    :cond_127
    move/from16 v5, v16

    goto/16 :goto_10a

    :sswitch_aa
    const-string v5, "sourceDotLottieURI"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_128

    goto/16 :goto_109

    :cond_128
    move/from16 v5, v17

    goto/16 :goto_10a

    :sswitch_ab
    const-string v5, "textFiltersAndroid"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_129

    goto/16 :goto_109

    :cond_129
    move/from16 v5, v18

    goto :goto_10a

    :sswitch_ac
    const-string v5, "progress"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12a

    goto/16 :goto_109

    :cond_12a
    move/from16 v5, v20

    goto :goto_10a

    :sswitch_ad
    const-string v5, "cacheComposition"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12b

    goto/16 :goto_109

    :cond_12b
    move/from16 v5, v21

    goto :goto_10a

    :sswitch_ae
    const-string v5, "sourceName"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12c

    goto/16 :goto_109

    :cond_12c
    move/from16 v5, v22

    goto :goto_10a

    :sswitch_af
    const-string v5, "sourceJson"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12d

    goto/16 :goto_109

    :cond_12d
    move/from16 v5, v23

    goto :goto_10a

    :sswitch_b0
    const-string v5, "textFiltersIOS"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12e

    goto/16 :goto_109

    :cond_12e
    move/from16 v5, v24

    goto :goto_10a

    :sswitch_b1
    const-string v5, "sourceURL"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12f

    goto/16 :goto_109

    :cond_12f
    move/from16 v5, v26

    goto :goto_10a

    :sswitch_b2
    const-string v5, "imageAssetsFolder"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_130

    goto/16 :goto_109

    :cond_130
    move/from16 v5, v27

    :cond_131
    :goto_10a
    packed-switch v5, :pswitch_data_9

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_127

    :pswitch_b4
    check-cast v4, LrU0;

    if-nez v3, :cond_132

    :goto_10b
    move/from16 v2, v27

    goto :goto_10c

    :cond_132
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_10b

    :goto_10c
    invoke-interface {v4, v1, v2}, LrU0;->setEnableMergePathsAndroidForKitKatAndAbove(Landroid/view/View;Z)V

    goto/16 :goto_127

    :pswitch_b5
    check-cast v4, LrU0;

    if-nez v3, :cond_133

    :goto_10d
    move-object/from16 v2, v19

    goto :goto_10e

    :cond_133
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_10d

    :goto_10e
    invoke-interface {v4, v1, v2}, LrU0;->setResizeMode(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_127

    :pswitch_b6
    check-cast v4, LrU0;

    if-nez v3, :cond_134

    :goto_10f
    move/from16 v2, v27

    goto :goto_110

    :cond_134
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_10f

    :goto_110
    invoke-interface {v4, v1, v2}, LrU0;->setAutoPlay(Landroid/view/View;Z)V

    goto/16 :goto_127

    :pswitch_b7
    check-cast v4, LrU0;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LrU0;->setColorFilters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_127

    :pswitch_b8
    check-cast v4, LrU0;

    if-nez v3, :cond_135

    :goto_111
    move-object/from16 v2, v19

    goto :goto_112

    :cond_135
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_111

    :goto_112
    invoke-interface {v4, v1, v2}, LrU0;->setRenderMode(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_127

    :pswitch_b9
    check-cast v4, LrU0;

    if-nez v3, :cond_136

    :goto_113
    move/from16 v2, v27

    goto :goto_114

    :cond_136
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_113

    :goto_114
    invoke-interface {v4, v1, v2}, LrU0;->setEnableSafeModeAndroid(Landroid/view/View;Z)V

    goto/16 :goto_127

    :pswitch_ba
    check-cast v4, LrU0;

    if-nez v3, :cond_137

    :goto_115
    move/from16 v2, v27

    goto :goto_116

    :cond_137
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_115

    :goto_116
    invoke-interface {v4, v1, v2}, LrU0;->setHardwareAccelerationAndroid(Landroid/view/View;Z)V

    goto/16 :goto_127

    :pswitch_bb
    check-cast v4, LrU0;

    if-nez v3, :cond_138

    goto :goto_117

    :cond_138
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    :goto_117
    invoke-interface {v4, v1, v13, v14}, LrU0;->setSpeed(Landroid/view/View;D)V

    goto/16 :goto_127

    :pswitch_bc
    check-cast v4, LrU0;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v4, v1, v2}, LrU0;->setDummy(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_127

    :pswitch_bd
    check-cast v4, LrU0;

    if-nez v3, :cond_139

    :goto_118
    move/from16 v2, v27

    goto :goto_119

    :cond_139
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_118

    :goto_119
    invoke-interface {v4, v1, v2}, LrU0;->setLoop(Landroid/view/View;Z)V

    goto/16 :goto_127

    :pswitch_be
    check-cast v4, LrU0;

    if-nez v3, :cond_13a

    :goto_11a
    move-object/from16 v2, v19

    goto :goto_11b

    :cond_13a
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_11a

    :goto_11b
    invoke-interface {v4, v1, v2}, LrU0;->setSourceDotLottieURI(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_127

    :pswitch_bf
    check-cast v4, LrU0;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LrU0;->setTextFiltersAndroid(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_127

    :pswitch_c0
    check-cast v4, LrU0;

    if-nez v3, :cond_13b

    const/4 v2, 0x0

    goto :goto_11c

    :cond_13b
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v2

    :goto_11c
    invoke-interface {v4, v1, v2}, LrU0;->setProgress(Landroid/view/View;F)V

    goto/16 :goto_127

    :pswitch_c1
    check-cast v4, LrU0;

    if-nez v3, :cond_13c

    :goto_11d
    move/from16 v2, v27

    goto :goto_11e

    :cond_13c
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_11d

    :goto_11e
    invoke-interface {v4, v1, v2}, LrU0;->setCacheComposition(Landroid/view/View;Z)V

    goto :goto_127

    :pswitch_c2
    check-cast v4, LrU0;

    if-nez v3, :cond_13d

    :goto_11f
    move-object/from16 v2, v19

    goto :goto_120

    :cond_13d
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_11f

    :goto_120
    invoke-interface {v4, v1, v2}, LrU0;->setSourceName(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_127

    :pswitch_c3
    check-cast v4, LrU0;

    if-nez v3, :cond_13e

    :goto_121
    move-object/from16 v2, v19

    goto :goto_122

    :cond_13e
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_121

    :goto_122
    invoke-interface {v4, v1, v2}, LrU0;->setSourceJson(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_127

    :pswitch_c4
    check-cast v4, LrU0;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LrU0;->setTextFiltersIOS(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_127

    :pswitch_c5
    check-cast v4, LrU0;

    if-nez v3, :cond_13f

    :goto_123
    move-object/from16 v2, v19

    goto :goto_124

    :cond_13f
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_123

    :goto_124
    invoke-interface {v4, v1, v2}, LrU0;->setSourceURL(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_127

    :pswitch_c6
    check-cast v4, LrU0;

    if-nez v3, :cond_140

    :goto_125
    move-object/from16 v2, v19

    goto :goto_126

    :cond_140
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_125

    :goto_126
    invoke-interface {v4, v1, v2}, LrU0;->setImageAssetsFolder(Landroid/view/View;Ljava/lang/String;)V

    :goto_127
    return-void

    :pswitch_c7
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_9

    :goto_128
    move/from16 v21, v25

    goto :goto_129

    :sswitch_b3
    const-string v5, "placement"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_146

    goto :goto_128

    :sswitch_b4
    const-string v5, "strLocalExtraParameters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_141

    goto :goto_128

    :cond_141
    move/from16 v21, v22

    goto :goto_129

    :sswitch_b5
    const-string v5, "extraParameters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_142

    goto :goto_128

    :cond_142
    move/from16 v21, v23

    goto :goto_129

    :sswitch_b6
    const-string v5, "customData"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_143

    goto :goto_128

    :cond_143
    move/from16 v21, v24

    goto :goto_129

    :sswitch_b7
    const-string v5, "adUnitId"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_144

    goto :goto_128

    :cond_144
    move/from16 v21, v26

    goto :goto_129

    :sswitch_b8
    const-string v5, "boolLocalExtraParameters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_145

    goto :goto_128

    :cond_145
    move/from16 v21, v27

    :cond_146
    :goto_129
    packed-switch v21, :pswitch_data_a

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_130

    :pswitch_c8
    check-cast v4, LBg;

    if-nez v3, :cond_147

    :goto_12a
    move-object/from16 v2, v19

    goto :goto_12b

    :cond_147
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_12a

    :goto_12b
    invoke-interface {v4, v1, v2}, LBg;->setPlacement(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_130

    :pswitch_c9
    check-cast v4, LBg;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LBg;->setStrLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_130

    :pswitch_ca
    check-cast v4, LBg;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LBg;->setExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_130

    :pswitch_cb
    check-cast v4, LBg;

    if-nez v3, :cond_148

    :goto_12c
    move-object/from16 v2, v19

    goto :goto_12d

    :cond_148
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_12c

    :goto_12d
    invoke-interface {v4, v1, v2}, LBg;->setCustomData(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_130

    :pswitch_cc
    check-cast v4, LBg;

    if-nez v3, :cond_149

    :goto_12e
    move-object/from16 v2, v19

    goto :goto_12f

    :cond_149
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_12e

    :goto_12f
    invoke-interface {v4, v1, v2}, LBg;->setAdUnitId(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_130

    :pswitch_cd
    check-cast v4, LBg;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LBg;->setBoolLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    :goto_130
    return-void

    :pswitch_ce
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_a

    :goto_131
    move/from16 v15, v25

    goto/16 :goto_132

    :sswitch_b9
    const-string v5, "placement"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_154

    goto :goto_131

    :sswitch_ba
    const-string v5, "strLocalExtraParameters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14a

    goto :goto_131

    :cond_14a
    move/from16 v15, v16

    goto/16 :goto_132

    :sswitch_bb
    const-string v5, "autoRefresh"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14b

    goto :goto_131

    :cond_14b
    move/from16 v15, v17

    goto/16 :goto_132

    :sswitch_bc
    const-string v5, "adaptiveBannerEnabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14c

    goto :goto_131

    :cond_14c
    move/from16 v15, v18

    goto :goto_132

    :sswitch_bd
    const-string v5, "extraParameters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14d

    goto :goto_131

    :cond_14d
    move/from16 v15, v20

    goto :goto_132

    :sswitch_be
    const-string v5, "customData"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14e

    goto :goto_131

    :cond_14e
    move/from16 v15, v21

    goto :goto_132

    :sswitch_bf
    const-string v5, "adViewId"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14f

    goto :goto_131

    :cond_14f
    move/from16 v15, v22

    goto :goto_132

    :sswitch_c0
    const-string v5, "adUnitId"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_150

    goto :goto_131

    :cond_150
    move/from16 v15, v23

    goto :goto_132

    :sswitch_c1
    const-string v5, "loadOnMount"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_151

    goto :goto_131

    :cond_151
    move/from16 v15, v24

    goto :goto_132

    :sswitch_c2
    const-string v5, "boolLocalExtraParameters"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_152

    goto :goto_131

    :cond_152
    move/from16 v15, v26

    goto :goto_132

    :sswitch_c3
    const-string v5, "adFormat"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_153

    goto/16 :goto_131

    :cond_153
    move/from16 v15, v27

    :cond_154
    :goto_132
    packed-switch v15, :pswitch_data_b

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_142

    :pswitch_cf
    check-cast v4, Lug;

    if-nez v3, :cond_155

    :goto_133
    move-object/from16 v2, v19

    goto :goto_134

    :cond_155
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_133

    :goto_134
    invoke-interface {v4, v1, v2}, Lug;->setPlacement(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_142

    :pswitch_d0
    check-cast v4, Lug;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lug;->setStrLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_142

    :pswitch_d1
    check-cast v4, Lug;

    if-nez v3, :cond_156

    :goto_135
    move/from16 v2, v26

    goto :goto_136

    :cond_156
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_135

    :goto_136
    invoke-interface {v4, v1, v2}, Lug;->setAutoRefresh(Landroid/view/View;Z)V

    goto/16 :goto_142

    :pswitch_d2
    check-cast v4, Lug;

    if-nez v3, :cond_157

    :goto_137
    move/from16 v2, v26

    goto :goto_138

    :cond_157
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_137

    :goto_138
    invoke-interface {v4, v1, v2}, Lug;->setAdaptiveBannerEnabled(Landroid/view/View;Z)V

    goto/16 :goto_142

    :pswitch_d3
    check-cast v4, Lug;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lug;->setExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_142

    :pswitch_d4
    check-cast v4, Lug;

    if-nez v3, :cond_158

    :goto_139
    move-object/from16 v2, v19

    goto :goto_13a

    :cond_158
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_139

    :goto_13a
    invoke-interface {v4, v1, v2}, Lug;->setCustomData(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_142

    :pswitch_d5
    check-cast v4, Lug;

    if-nez v3, :cond_159

    goto :goto_13b

    :cond_159
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    :goto_13b
    invoke-interface {v4, v1, v13, v14}, Lug;->setAdViewId(Landroid/view/View;D)V

    goto :goto_142

    :pswitch_d6
    check-cast v4, Lug;

    if-nez v3, :cond_15a

    :goto_13c
    move-object/from16 v2, v19

    goto :goto_13d

    :cond_15a
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_13c

    :goto_13d
    invoke-interface {v4, v1, v2}, Lug;->setAdUnitId(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_142

    :pswitch_d7
    check-cast v4, Lug;

    if-nez v3, :cond_15b

    :goto_13e
    move/from16 v2, v26

    goto :goto_13f

    :cond_15b
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_13e

    :goto_13f
    invoke-interface {v4, v1, v2}, Lug;->setLoadOnMount(Landroid/view/View;Z)V

    goto :goto_142

    :pswitch_d8
    check-cast v4, Lug;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, Lug;->setBoolLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_142

    :pswitch_d9
    check-cast v4, Lug;

    if-nez v3, :cond_15c

    :goto_140
    move-object/from16 v2, v19

    goto :goto_141

    :cond_15c
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_140

    :goto_141
    invoke-interface {v4, v1, v2}, Lug;->setAdFormat(Landroid/view/View;Ljava/lang/String;)V

    :goto_142
    return-void

    :pswitch_da
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_b

    :goto_143
    move/from16 v17, v25

    goto/16 :goto_144

    :sswitch_c4
    const-string v5, "trackColorForTrue"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_165

    goto :goto_143

    :sswitch_c5
    const-string v5, "thumbTintColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15d

    goto :goto_143

    :cond_15d
    move/from16 v17, v18

    goto :goto_144

    :sswitch_c6
    const-string v5, "trackColorForFalse"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15e

    goto :goto_143

    :cond_15e
    move/from16 v17, v20

    goto :goto_144

    :sswitch_c7
    const-string v5, "disabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15f

    goto :goto_143

    :cond_15f
    move/from16 v17, v21

    goto :goto_144

    :sswitch_c8
    const-string v5, "value"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_160

    goto :goto_143

    :cond_160
    move/from16 v17, v22

    goto :goto_144

    :sswitch_c9
    const-string v5, "on"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_161

    goto :goto_143

    :cond_161
    move/from16 v17, v23

    goto :goto_144

    :sswitch_ca
    const-string v5, "trackTintColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_162

    goto :goto_143

    :cond_162
    move/from16 v17, v24

    goto :goto_144

    :sswitch_cb
    const-string v5, "enabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_163

    goto :goto_143

    :cond_163
    move/from16 v17, v26

    goto :goto_144

    :sswitch_cc
    const-string v5, "thumbColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_164

    goto :goto_143

    :cond_164
    move/from16 v17, v27

    :cond_165
    :goto_144
    packed-switch v17, :pswitch_data_c

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_14d

    :pswitch_db
    check-cast v4, LRa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LRa;->setTrackColorForTrue(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_14d

    :pswitch_dc
    check-cast v4, LRa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LRa;->setThumbTintColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_14d

    :pswitch_dd
    check-cast v4, LRa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LRa;->setTrackColorForFalse(Landroid/view/View;Ljava/lang/Integer;)V

    goto/16 :goto_14d

    :pswitch_de
    check-cast v4, LRa;

    if-nez v3, :cond_166

    :goto_145
    move/from16 v2, v27

    goto :goto_146

    :cond_166
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_145

    :goto_146
    invoke-interface {v4, v1, v2}, LRa;->setDisabled(Landroid/view/View;Z)V

    goto :goto_14d

    :pswitch_df
    check-cast v4, LRa;

    if-nez v3, :cond_167

    :goto_147
    move/from16 v2, v27

    goto :goto_148

    :cond_167
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_147

    :goto_148
    invoke-interface {v4, v1, v2}, LRa;->setValue(Landroid/view/View;Z)V

    goto :goto_14d

    :pswitch_e0
    check-cast v4, LRa;

    if-nez v3, :cond_168

    :goto_149
    move/from16 v2, v27

    goto :goto_14a

    :cond_168
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_149

    :goto_14a
    invoke-interface {v4, v1, v2}, LRa;->setOn(Landroid/view/View;Z)V

    goto :goto_14d

    :pswitch_e1
    check-cast v4, LRa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LRa;->setTrackTintColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_14d

    :pswitch_e2
    check-cast v4, LRa;

    if-nez v3, :cond_169

    :goto_14b
    move/from16 v2, v26

    goto :goto_14c

    :cond_169
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_14b

    :goto_14c
    invoke-interface {v4, v1, v2}, LRa;->setEnabled(Landroid/view/View;Z)V

    goto :goto_14d

    :pswitch_e3
    check-cast v4, LRa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LRa;->setThumbColor(Landroid/view/View;Ljava/lang/Integer;)V

    :goto_14d
    return-void

    :pswitch_e4
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_c

    :goto_14e
    move/from16 v21, v25

    goto :goto_14f

    :sswitch_cd
    const-string v5, "size"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16f

    goto :goto_14e

    :sswitch_ce
    const-string v5, "refreshing"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16a

    goto :goto_14e

    :cond_16a
    move/from16 v21, v22

    goto :goto_14f

    :sswitch_cf
    const-string v5, "progressViewOffset"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16b

    goto :goto_14e

    :cond_16b
    move/from16 v21, v23

    goto :goto_14f

    :sswitch_d0
    const-string v5, "progressBackgroundColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16c

    goto :goto_14e

    :cond_16c
    move/from16 v21, v24

    goto :goto_14f

    :sswitch_d1
    const-string v5, "colors"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16d

    goto :goto_14e

    :cond_16d
    move/from16 v21, v26

    goto :goto_14f

    :sswitch_d2
    const-string v5, "enabled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16e

    goto :goto_14e

    :cond_16e
    move/from16 v21, v27

    :cond_16f
    :goto_14f
    packed-switch v21, :pswitch_data_d

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_155

    :pswitch_e5
    check-cast v4, LQa;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, LQa;->setSize(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_155

    :pswitch_e6
    check-cast v4, LQa;

    if-nez v3, :cond_170

    :goto_150
    move/from16 v2, v27

    goto :goto_151

    :cond_170
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_150

    :goto_151
    invoke-interface {v4, v1, v2}, LQa;->setRefreshing(Landroid/view/View;Z)V

    goto :goto_155

    :pswitch_e7
    check-cast v4, LQa;

    if-nez v3, :cond_171

    const/4 v2, 0x0

    goto :goto_152

    :cond_171
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v2

    :goto_152
    invoke-interface {v4, v1, v2}, LQa;->setProgressViewOffset(Landroid/view/View;F)V

    goto :goto_155

    :pswitch_e8
    check-cast v4, LQa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LQa;->setProgressBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_155

    :pswitch_e9
    check-cast v4, LQa;

    move-object v2, v3

    check-cast v2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v4, v1, v2}, LQa;->setColors(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_155

    :pswitch_ea
    check-cast v4, LQa;

    if-nez v3, :cond_172

    :goto_153
    move/from16 v2, v26

    goto :goto_154

    :cond_172
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_153

    :goto_154
    invoke-interface {v4, v1, v2}, LQa;->setEnabled(Landroid/view/View;Z)V

    :goto_155
    return-void

    :pswitch_eb
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_d

    :goto_156
    move/from16 v20, v25

    goto :goto_157

    :sswitch_d3
    const-string v5, "styleAttr"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_179

    goto :goto_156

    :sswitch_d4
    const-string v5, "animating"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_173

    goto :goto_156

    :cond_173
    move/from16 v20, v21

    goto :goto_157

    :sswitch_d5
    const-string v5, "indeterminate"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_174

    goto :goto_156

    :cond_174
    move/from16 v20, v22

    goto :goto_157

    :sswitch_d6
    const-string v5, "color"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_175

    goto :goto_156

    :cond_175
    move/from16 v20, v23

    goto :goto_157

    :sswitch_d7
    const-string v5, "typeAttr"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_176

    goto :goto_156

    :cond_176
    move/from16 v20, v24

    goto :goto_157

    :sswitch_d8
    const-string v5, "testID"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_177

    goto :goto_156

    :cond_177
    move/from16 v20, v26

    goto :goto_157

    :sswitch_d9
    const-string v5, "progress"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_178

    goto :goto_156

    :cond_178
    move/from16 v20, v27

    :cond_179
    :goto_157
    packed-switch v20, :pswitch_data_e

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_162

    :pswitch_ec
    check-cast v4, LBa;

    if-nez v3, :cond_17a

    :goto_158
    move-object/from16 v2, v19

    goto :goto_159

    :cond_17a
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_158

    :goto_159
    invoke-interface {v4, v1, v2}, LBa;->setStyleAttr(Landroid/view/View;Ljava/lang/String;)V

    goto/16 :goto_162

    :pswitch_ed
    check-cast v4, LBa;

    if-nez v3, :cond_17b

    :goto_15a
    move/from16 v2, v26

    goto :goto_15b

    :cond_17b
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    goto :goto_15a

    :goto_15b
    invoke-interface {v4, v1, v2}, LBa;->setAnimating(Landroid/view/View;Z)V

    goto :goto_162

    :pswitch_ee
    check-cast v4, LBa;

    if-nez v3, :cond_17c

    :goto_15c
    move/from16 v2, v27

    goto :goto_15d

    :cond_17c
    move-object v2, v3

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    goto :goto_15c

    :goto_15d
    invoke-interface {v4, v1, v2}, LBa;->setIndeterminate(Landroid/view/View;Z)V

    goto :goto_162

    :pswitch_ef
    check-cast v4, LBa;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, LBa;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_162

    :pswitch_f0
    check-cast v4, LBa;

    if-nez v3, :cond_17d

    :goto_15e
    move-object/from16 v2, v19

    goto :goto_15f

    :cond_17d
    move-object/from16 v19, v3

    check-cast v19, Ljava/lang/String;

    goto :goto_15e

    :goto_15f
    invoke-interface {v4, v1, v2}, LBa;->setTypeAttr(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_162

    :pswitch_f1
    check-cast v4, LBa;

    if-nez v3, :cond_17e

    const-string v2, ""

    goto :goto_160

    :cond_17e
    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    :goto_160
    invoke-interface {v4, v1, v2}, LBa;->setTestID(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_162

    :pswitch_f2
    check-cast v4, LBa;

    if-nez v3, :cond_17f

    goto :goto_161

    :cond_17f
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    :goto_161
    invoke-interface {v4, v1, v13, v14}, LBa;->setProgress(Landroid/view/View;D)V

    :goto_162
    return-void

    :pswitch_f3
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_e

    :goto_163
    move/from16 v21, v25

    goto :goto_164

    :sswitch_da
    const-string v5, "drawerLockMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_185

    goto :goto_163

    :sswitch_db
    const-string v5, "drawerPosition"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_180

    goto :goto_163

    :cond_180
    move/from16 v21, v22

    goto :goto_164

    :sswitch_dc
    const-string v5, "drawerWidth"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_181

    goto :goto_163

    :cond_181
    move/from16 v21, v23

    goto :goto_164

    :sswitch_dd
    const-string v5, "keyboardDismissMode"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_182

    goto :goto_163

    :cond_182
    move/from16 v21, v24

    goto :goto_164

    :sswitch_de
    const-string v5, "drawerBackgroundColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_183

    goto :goto_163

    :cond_183
    move/from16 v21, v26

    goto :goto_164

    :sswitch_df
    const-string v5, "statusBarBackgroundColor"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_184

    goto :goto_163

    :cond_184
    move/from16 v21, v27

    :cond_185
    :goto_164
    packed-switch v21, :pswitch_data_f

    invoke-super/range {p0 .. p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_167

    :pswitch_f4
    check-cast v4, Lo9;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lo9;->setDrawerLockMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_167

    :pswitch_f5
    check-cast v4, Lo9;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lo9;->setDrawerPosition(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_167

    :pswitch_f6
    check-cast v4, Lo9;

    if-nez v3, :cond_186

    :goto_165
    move-object/from16 v2, v19

    goto :goto_166

    :cond_186
    move-object v2, v3

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v19

    goto :goto_165

    :goto_166
    invoke-interface {v4, v1, v2}, Lo9;->setDrawerWidth(Landroid/view/View;Ljava/lang/Float;)V

    goto :goto_167

    :pswitch_f7
    check-cast v4, Lo9;

    move-object v2, v3

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v1, v2}, Lo9;->setKeyboardDismissMode(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_167

    :pswitch_f8
    check-cast v4, Lo9;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Lo9;->setDrawerBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    goto :goto_167

    :pswitch_f9
    check-cast v4, Lo9;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v3, v2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v1, v2}, Lo9;->setStatusBarBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    :goto_167
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f3
        :pswitch_eb
        :pswitch_e4
        :pswitch_da
        :pswitch_ce
        :pswitch_c7
        :pswitch_0
        :pswitch_b3
        :pswitch_a7
        :pswitch_9d
        :pswitch_4d
        :pswitch_41
        :pswitch_40
        :pswitch_3c
        :pswitch_3b
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_11
        :pswitch_10
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x9ea6485 -> :sswitch_2
        0x7747e53 -> :sswitch_1
        0x61128152 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x7955e281 -> :sswitch_5
        0x368f3a -> :sswitch_4
        0x8967104 -> :sswitch_3
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x7955e281 -> :sswitch_2e
        -0x76b75f5a -> :sswitch_2d
        -0x737a3646 -> :sswitch_2c
        -0x6f92cc30 -> :sswitch_2b
        -0x6e7b0e48 -> :sswitch_2a
        -0x6ac1917e -> :sswitch_29
        -0x675c3aee -> :sswitch_28
        -0x61113969 -> :sswitch_27
        -0x506a6dba -> :sswitch_26
        -0x4ecd6817 -> :sswitch_25
        -0x44e94228 -> :sswitch_24
        -0x4496763e -> :sswitch_23
        -0x3e6b8d3e -> :sswitch_22
        -0x3a0986de -> :sswitch_21
        -0x39259890 -> :sswitch_20
        -0x38c1d7de -> :sswitch_1f
        -0x226f2e24 -> :sswitch_1e
        -0x1b948ebc -> :sswitch_1d
        -0x1888a159 -> :sswitch_1c
        -0x16be52c3 -> :sswitch_1b
        -0x1056680e -> :sswitch_1a
        -0xf53acd0 -> :sswitch_19
        -0x9ea6485 -> :sswitch_18
        0x1088bcb -> :sswitch_17
        0x7befa22 -> :sswitch_16
        0xb3022bf -> :sswitch_15
        0xd90a1c4 -> :sswitch_14
        0xe6b0c52 -> :sswitch_13
        0x1955fa09 -> :sswitch_12
        0x2741eefc -> :sswitch_11
        0x40806965 -> :sswitch_10
        0x42362208 -> :sswitch_f
        0x4285947a -> :sswitch_e
        0x4416c00f -> :sswitch_d
        0x4ba38bbe -> :sswitch_c
        0x4cb89273 -> :sswitch_b
        0x50f08f6e -> :sswitch_a
        0x52b16dc3 -> :sswitch_9
        0x670fd7dc -> :sswitch_8
        0x78fa4565 -> :sswitch_7
        0x7d048c58 -> :sswitch_6
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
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
    .end packed-switch

    :sswitch_data_3
    .sparse-switch
        0x35e001 -> :sswitch_31
        0x5a72f63 -> :sswitch_30
        0x10263a7c -> :sswitch_2f
    .end sparse-switch

    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
    .end packed-switch

    :sswitch_data_4
    .sparse-switch
        -0x7fbd551e -> :sswitch_3c
        -0x5ff074bf -> :sswitch_3b
        -0x2e3618ed -> :sswitch_3a
        -0x117e564a -> :sswitch_39
        0x2b158697 -> :sswitch_38
        0x2bf974e5 -> :sswitch_37
        0x2c2c84fa -> :sswitch_36
        0x52b237ac -> :sswitch_35
        0x6487be9e -> :sswitch_34
        0x6cd11fc5 -> :sswitch_33
        0x76486943 -> :sswitch_32
    .end sparse-switch

    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
    .end packed-switch

    :sswitch_data_5
    .sparse-switch
        -0x781574ed -> :sswitch_8b
        -0x6ddfea89 -> :sswitch_8a
        -0x6c93c106 -> :sswitch_89
        -0x678c0640 -> :sswitch_88
        -0x66d9f539 -> :sswitch_87
        -0x662b5324 -> :sswitch_86
        -0x644b02a8 -> :sswitch_85
        -0x6223823e -> :sswitch_84
        -0x61e476b4 -> :sswitch_83
        -0x5fd28b0c -> :sswitch_82
        -0x5d1a4063 -> :sswitch_81
        -0x5d081f1e -> :sswitch_80
        -0x5cb83f37 -> :sswitch_7f
        -0x5c369a5f -> :sswitch_7e
        -0x563c311a -> :sswitch_7d
        -0x54db4b54 -> :sswitch_7c
        -0x534a0abf -> :sswitch_7b
        -0x4ec079fc -> :sswitch_7a
        -0x449b944c -> :sswitch_79
        -0x4492f196 -> :sswitch_78
        -0x4458d9d8 -> :sswitch_77
        -0x43dd523c -> :sswitch_76
        -0x3c249141 -> :sswitch_75
        -0x3bcf8160 -> :sswitch_74
        -0x36f6028a -> :sswitch_73
        -0x360fb140 -> :sswitch_72
        -0x2fb958e2 -> :sswitch_71
        -0x2bd69ff2 -> :sswitch_70
        -0x2b64a590 -> :sswitch_6f
        -0x2b5440bb -> :sswitch_6e
        -0x23c6ba25 -> :sswitch_6d
        -0x2218c523 -> :sswitch_6c
        -0x210233bb -> :sswitch_6b
        -0x1df149eb -> :sswitch_6a
        -0x17350244 -> :sswitch_69
        -0x16a962c5 -> :sswitch_68
        -0x122e8f79 -> :sswitch_67
        -0xd908e93 -> :sswitch_66
        -0xad6be37 -> :sswitch_65
        -0x7a5e62a -> :sswitch_64
        -0x79d3c03 -> :sswitch_63
        -0x6375767 -> :sswitch_62
        0x42f7a46 -> :sswitch_61
        0x430daeb -> :sswitch_60
        0x5d27586 -> :sswitch_5f
        0x83bf978 -> :sswitch_5e
        0xcd48b9d -> :sswitch_5d
        0xd7ae4dd -> :sswitch_5c
        0x12900dfa -> :sswitch_5b
        0x15f50d5c -> :sswitch_5a
        0x17ad5d5f -> :sswitch_59
        0x1a57a074 -> :sswitch_58
        0x1c5cea8c -> :sswitch_57
        0x1d98313c -> :sswitch_56
        0x2337f2cc -> :sswitch_55
        0x2d5b5ec1 -> :sswitch_54
        0x305c2024 -> :sswitch_53
        0x318750d2 -> :sswitch_52
        0x4025a1ea -> :sswitch_51
        0x43d84229 -> :sswitch_50
        0x45c8eeb0 -> :sswitch_4f
        0x463017ca -> :sswitch_4e
        0x48b6e3a6 -> :sswitch_4d
        0x4a299bf7 -> :sswitch_4c
        0x4e103450 -> :sswitch_4b
        0x5022225b -> :sswitch_4a
        0x51037c4d -> :sswitch_49
        0x5a2c67ed -> :sswitch_48
        0x5acb1591 -> :sswitch_47
        0x69ca70ae -> :sswitch_46
        0x6c08f151 -> :sswitch_45
        0x6c176554 -> :sswitch_44
        0x6e497e7c -> :sswitch_43
        0x6f649a6c -> :sswitch_42
        0x708bcc37 -> :sswitch_41
        0x7232cc88 -> :sswitch_40
        0x7ba883de -> :sswitch_3f
        0x7ee6439f -> :sswitch_3e
        0x7ff4e223 -> :sswitch_3d
    .end sparse-switch

    :pswitch_data_6
    .packed-switch 0x0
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
        :pswitch_8b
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
        :pswitch_6c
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
    .end packed-switch

    :sswitch_data_6
    .sparse-switch
        -0x7491e48b -> :sswitch_94
        -0x6a53c5ef -> :sswitch_93
        -0x55cd0a30 -> :sswitch_92
        -0x4ec079fc -> :sswitch_91
        -0x449b944c -> :sswitch_90
        -0x2d8e671a -> :sswitch_8f
        0x1f90e008 -> :sswitch_8e
        0x416f6d1d -> :sswitch_8d
        0x4981ebf3 -> :sswitch_8c
    .end sparse-switch

    :pswitch_data_7
    .packed-switch 0x0
        :pswitch_a6
        :pswitch_a5
        :pswitch_a4
        :pswitch_a3
        :pswitch_a2
        :pswitch_a1
        :pswitch_a0
        :pswitch_9f
        :pswitch_9e
    .end packed-switch

    :sswitch_data_7
    .sparse-switch
        -0x6e5d7149 -> :sswitch_9f
        -0x6e46a78f -> :sswitch_9e
        -0x66e3a2ae -> :sswitch_9d
        -0x60775357 -> :sswitch_9c
        -0x44e94228 -> :sswitch_9b
        -0x4255de3c -> :sswitch_9a
        -0x2f65d65d -> :sswitch_99
        0x1bd1f072 -> :sswitch_98
        0x4285947a -> :sswitch_97
        0x4749621f -> :sswitch_96
        0x7911bcde -> :sswitch_95
    .end sparse-switch

    :pswitch_data_8
    .packed-switch 0x0
        :pswitch_b2
        :pswitch_b1
        :pswitch_b0
        :pswitch_af
        :pswitch_ae
        :pswitch_ad
        :pswitch_ac
        :pswitch_ab
        :pswitch_aa
        :pswitch_a9
        :pswitch_a8
    .end packed-switch

    :sswitch_data_8
    .sparse-switch
        -0x731ba534 -> :sswitch_b2
        -0x653bd8ac -> :sswitch_b1
        -0x609b00e1 -> :sswitch_b0
        -0x4243bc5d -> :sswitch_af
        -0x42422eba -> :sswitch_ae
        -0x3ff56338 -> :sswitch_ad
        -0x3bab3dd3 -> :sswitch_ac
        -0x18a4377f -> :sswitch_ab
        -0xc29f641 -> :sswitch_aa
        0x32c6a4 -> :sswitch_a9
        0x5b804a8 -> :sswitch_a8
        0x6890047 -> :sswitch_a7
        0x17c972c7 -> :sswitch_a6
        0x470d217c -> :sswitch_a5
        0x47293459 -> :sswitch_a4
        0x54138718 -> :sswitch_a3
        0x55bf6d83 -> :sswitch_a2
        0x7a2cd077 -> :sswitch_a1
        0x7dd7e061 -> :sswitch_a0
    .end sparse-switch

    :pswitch_data_9
    .packed-switch 0x0
        :pswitch_c6
        :pswitch_c5
        :pswitch_c4
        :pswitch_c3
        :pswitch_c2
        :pswitch_c1
        :pswitch_c0
        :pswitch_bf
        :pswitch_be
        :pswitch_bd
        :pswitch_bc
        :pswitch_bb
        :pswitch_ba
        :pswitch_b9
        :pswitch_b8
        :pswitch_b7
        :pswitch_b6
        :pswitch_b5
        :pswitch_b4
    .end packed-switch

    :sswitch_data_9
    .sparse-switch
        -0x72bf16c7 -> :sswitch_b8
        -0x62735c3e -> :sswitch_b7
        -0x5e4e3145 -> :sswitch_b6
        -0x2f2ca1e6 -> :sswitch_b5
        0x29a10300 -> :sswitch_b4
        0x6ade12e5 -> :sswitch_b3
    .end sparse-switch

    :pswitch_data_a
    .packed-switch 0x0
        :pswitch_cd
        :pswitch_cc
        :pswitch_cb
        :pswitch_ca
        :pswitch_c9
        :pswitch_c8
    .end packed-switch

    :sswitch_data_a
    .sparse-switch
        -0x7bf9f606 -> :sswitch_c3
        -0x72bf16c7 -> :sswitch_c2
        -0x6e964a4c -> :sswitch_c1
        -0x62735c3e -> :sswitch_c0
        -0x6106bf5d -> :sswitch_bf
        -0x5e4e3145 -> :sswitch_be
        -0x2f2ca1e6 -> :sswitch_bd
        -0x19887c61 -> :sswitch_bc
        -0x1237a5d4 -> :sswitch_bb
        0x29a10300 -> :sswitch_ba
        0x6ade12e5 -> :sswitch_b9
    .end sparse-switch

    :pswitch_data_b
    .packed-switch 0x0
        :pswitch_d9
        :pswitch_d8
        :pswitch_d7
        :pswitch_d6
        :pswitch_d5
        :pswitch_d4
        :pswitch_d3
        :pswitch_d2
        :pswitch_d1
        :pswitch_d0
        :pswitch_cf
    .end packed-switch

    :sswitch_data_b
    .sparse-switch
        -0x67dbbcd3 -> :sswitch_cc
        -0x5ff074bf -> :sswitch_cb
        -0x1120fbe3 -> :sswitch_ca
        0xddf -> :sswitch_c9
        0x6ac9171 -> :sswitch_c8
        0x10263a7c -> :sswitch_c7
        0x40a6a2d2 -> :sswitch_c6
        0x71fbaff2 -> :sswitch_c5
        0x7dfb79ff -> :sswitch_c4
    .end sparse-switch

    :pswitch_data_c
    .packed-switch 0x0
        :pswitch_e3
        :pswitch_e2
        :pswitch_e1
        :pswitch_e0
        :pswitch_df
        :pswitch_de
        :pswitch_dd
        :pswitch_dc
        :pswitch_db
    .end packed-switch

    :sswitch_data_c
    .sparse-switch
        -0x5ff074bf -> :sswitch_d2
        -0x50c14290 -> :sswitch_d1
        -0x34c25318 -> :sswitch_d0
        -0x18cc3a5b -> :sswitch_cf
        -0x132eacd9 -> :sswitch_ce
        0x35e001 -> :sswitch_cd
    .end sparse-switch

    :pswitch_data_d
    .packed-switch 0x0
        :pswitch_ea
        :pswitch_e9
        :pswitch_e8
        :pswitch_e7
        :pswitch_e6
        :pswitch_e5
    .end packed-switch

    :sswitch_data_d
    .sparse-switch
        -0x3bab3dd3 -> :sswitch_d9
        -0x34488ed3 -> :sswitch_d8
        -0x28584fb5 -> :sswitch_d7
        0x5a72f63 -> :sswitch_d6
        0x25bcecbb -> :sswitch_d5
        0x42ab1b5e -> :sswitch_d4
        0x6b922b42 -> :sswitch_d3
    .end sparse-switch

    :pswitch_data_e
    .packed-switch 0x0
        :pswitch_f2
        :pswitch_f1
        :pswitch_f0
        :pswitch_ef
        :pswitch_ee
        :pswitch_ed
        :pswitch_ec
    .end packed-switch

    :sswitch_data_e
    .sparse-switch
        -0x7c1ea22c -> :sswitch_df
        -0x498b6a5c -> :sswitch_de
        -0x2d8e671a -> :sswitch_dd
        0xffd3355 -> :sswitch_dc
        0x297a753a -> :sswitch_db
        0x6eb2c17f -> :sswitch_da
    .end sparse-switch

    :pswitch_data_f
    .packed-switch 0x0
        :pswitch_f9
        :pswitch_f8
        :pswitch_f7
        :pswitch_f6
        :pswitch_f5
        :pswitch_f4
    .end packed-switch
.end method

.method public Y(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 9

    iget v0, p0, Ln9;->c:I

    const-string v1, "loadAd"

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, -0x1

    const/4 v7, 0x1

    const/4 v8, 0x0

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->Y(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :sswitch_0
    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_1

    :goto_0
    move v2, v6

    goto :goto_1

    :sswitch_1
    const-string v1, "setText"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    goto :goto_0

    :sswitch_2
    const-string v1, "focus"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    move v2, v3

    goto :goto_1

    :sswitch_3
    const-string v1, "blur"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    move v2, v4

    goto :goto_1

    :sswitch_4
    const-string v1, "toggleCancelButton"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    move v2, v5

    goto :goto_1

    :sswitch_5
    const-string v1, "clearText"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_0

    :cond_3
    move v2, v7

    goto :goto_1

    :sswitch_6
    const-string v1, "cancelSearch"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    goto :goto_0

    :cond_4
    move v2, v8

    :cond_5
    :goto_1
    packed-switch v2, :pswitch_data_0

    goto :goto_2

    :pswitch_0
    check-cast v0, Ldx1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ldx1;->setText(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_2

    :pswitch_1
    check-cast v0, Ldx1;

    invoke-interface {v0, p1}, Ldx1;->focus(Landroid/view/View;)V

    goto :goto_2

    :pswitch_2
    check-cast v0, Ldx1;

    invoke-interface {v0, p1}, Ldx1;->blur(Landroid/view/View;)V

    goto :goto_2

    :pswitch_3
    check-cast v0, Ldx1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    invoke-interface {v0, p1, p2}, Ldx1;->toggleCancelButton(Landroid/view/View;Z)V

    goto :goto_2

    :pswitch_4
    check-cast v0, Ldx1;

    invoke-interface {v0, p1}, Ldx1;->clearText(Landroid/view/View;)V

    goto :goto_2

    :pswitch_5
    check-cast v0, Ldx1;

    invoke-interface {v0, p1}, Ldx1;->cancelSearch(Landroid/view/View;)V

    :goto_2
    return-void

    :sswitch_7
    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_2

    :goto_3
    move v2, v6

    goto/16 :goto_4

    :sswitch_8
    const-string v1, "injectJavaScript"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    goto :goto_3

    :cond_6
    const/16 v2, 0xa

    goto/16 :goto_4

    :sswitch_9
    const-string v1, "postMessage"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    goto :goto_3

    :cond_7
    const/16 v2, 0x9

    goto/16 :goto_4

    :sswitch_a
    const-string v1, "requestFocus"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_8

    goto :goto_3

    :cond_8
    const/16 v2, 0x8

    goto/16 :goto_4

    :sswitch_b
    const-string v1, "clearHistory"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_9

    goto :goto_3

    :cond_9
    const/4 v2, 0x7

    goto :goto_4

    :sswitch_c
    const-string v1, "loadUrl"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_a

    goto :goto_3

    :cond_a
    const/4 v2, 0x6

    goto :goto_4

    :sswitch_d
    const-string v1, "clearFormData"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_10

    goto :goto_3

    :sswitch_e
    const-string v1, "goForward"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_b

    goto :goto_3

    :cond_b
    move v2, v3

    goto :goto_4

    :sswitch_f
    const-string v1, "clearCache"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c

    goto :goto_3

    :cond_c
    move v2, v4

    goto :goto_4

    :sswitch_10
    const-string v1, "reload"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_d

    goto :goto_3

    :cond_d
    move v2, v5

    goto :goto_4

    :sswitch_11
    const-string v1, "stopLoading"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_e

    goto :goto_3

    :cond_e
    move v2, v7

    goto :goto_4

    :sswitch_12
    const-string v1, "goBack"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_f

    goto :goto_3

    :cond_f
    move v2, v8

    :cond_10
    :goto_4
    packed-switch v2, :pswitch_data_1

    goto :goto_5

    :pswitch_6
    check-cast v0, Lvw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lvw1;->injectJavaScript(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_5

    :pswitch_7
    check-cast v0, Lvw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lvw1;->postMessage(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_5

    :pswitch_8
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->requestFocus(Landroid/view/View;)V

    goto :goto_5

    :pswitch_9
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->clearHistory(Landroid/view/View;)V

    goto :goto_5

    :pswitch_a
    check-cast v0, Lvw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lvw1;->loadUrl(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_5

    :pswitch_b
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->clearFormData(Landroid/view/View;)V

    goto :goto_5

    :pswitch_c
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->goForward(Landroid/view/View;)V

    goto :goto_5

    :pswitch_d
    check-cast v0, Lvw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    invoke-interface {v0, p1, p2}, Lvw1;->clearCache(Landroid/view/View;Z)V

    goto :goto_5

    :pswitch_e
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->reload(Landroid/view/View;)V

    goto :goto_5

    :pswitch_f
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->stopLoading(Landroid/view/View;)V

    goto :goto_5

    :pswitch_10
    check-cast v0, Lvw1;

    invoke-interface {v0, p1}, Lvw1;->goBack(Landroid/view/View;)V

    :goto_5
    return-void

    :sswitch_13
    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_3

    :goto_6
    move v5, v6

    goto :goto_7

    :sswitch_14
    const-string v1, "setPage"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_13

    goto :goto_6

    :sswitch_15
    const-string v1, "setScrollEnabledImperatively"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_11

    goto :goto_6

    :cond_11
    move v5, v7

    goto :goto_7

    :sswitch_16
    const-string v1, "setPageWithoutAnimation"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_12

    goto :goto_6

    :cond_12
    move v5, v8

    :cond_13
    :goto_7
    packed-switch v5, :pswitch_data_2

    goto :goto_8

    :pswitch_11
    check-cast v0, Ljw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result p2

    invoke-interface {v0, p1, p2}, Ljw1;->setPage(Landroid/view/View;I)V

    goto :goto_8

    :pswitch_12
    check-cast v0, Ljw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    invoke-interface {v0, p1, p2}, Ljw1;->setScrollEnabledImperatively(Landroid/view/View;Z)V

    goto :goto_8

    :pswitch_13
    check-cast v0, Ljw1;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result p2

    invoke-interface {v0, p1, p2}, Ljw1;->setPageWithoutAnimation(Landroid/view/View;I)V

    :goto_8
    return-void

    :sswitch_17
    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_4

    :goto_9
    move v4, v6

    goto :goto_a

    :sswitch_18
    const-string v1, "reset"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_17

    goto :goto_9

    :sswitch_19
    const-string v1, "pause"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_14

    goto :goto_9

    :cond_14
    move v4, v5

    goto :goto_a

    :sswitch_1a
    const-string v1, "play"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_15

    goto :goto_9

    :cond_15
    move v4, v7

    goto :goto_a

    :sswitch_1b
    const-string v1, "resume"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_16

    goto :goto_9

    :cond_16
    move v4, v8

    :cond_17
    :goto_a
    packed-switch v4, :pswitch_data_3

    goto :goto_b

    :pswitch_14
    check-cast v0, LrU0;

    invoke-interface {v0, p1}, LrU0;->reset(Landroid/view/View;)V

    goto :goto_b

    :pswitch_15
    check-cast v0, LrU0;

    invoke-interface {v0, p1}, LrU0;->pause(Landroid/view/View;)V

    goto :goto_b

    :pswitch_16
    check-cast v0, LrU0;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result p2

    invoke-interface {p3, v7}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result p3

    invoke-interface {v0, p1, p2, p3}, LrU0;->play(Landroid/view/View;II)V

    goto :goto_b

    :pswitch_17
    check-cast v0, LrU0;

    invoke-interface {v0, p1}, LrU0;->resume(Landroid/view/View;)V

    :goto_b
    return-void

    :sswitch_1c
    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_5

    :goto_c
    move v5, v6

    goto :goto_d

    :sswitch_1d
    const-string v1, "highlightElements"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1a

    goto :goto_c

    :sswitch_1e
    const-string v1, "highlightTraceUpdates"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_18

    goto :goto_c

    :cond_18
    move v5, v7

    goto :goto_d

    :sswitch_1f
    const-string v1, "clearElementsHighlights"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    goto :goto_c

    :cond_19
    move v5, v8

    :cond_1a
    :goto_d
    packed-switch v5, :pswitch_data_4

    goto :goto_e

    :pswitch_18
    check-cast v0, LhM;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getArray(I)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LhM;->highlightElements(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_e

    :pswitch_19
    check-cast v0, LhM;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getArray(I)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p2

    invoke-interface {v0, p1, p2}, LhM;->highlightTraceUpdates(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_e

    :pswitch_1a
    check-cast v0, LhM;

    invoke-interface {v0, p1}, LhM;->clearElementsHighlights(Landroid/view/View;)V

    :goto_e
    return-void

    :sswitch_20
    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_6

    :goto_f
    move v4, v6

    goto :goto_10

    :sswitch_21
    const-string v1, "destroyAd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1e

    goto :goto_f

    :sswitch_22
    const-string v1, "renderNativeAd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1b

    goto :goto_f

    :cond_1b
    move v4, v5

    goto :goto_10

    :sswitch_23
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1c

    goto :goto_f

    :cond_1c
    move v4, v7

    goto :goto_10

    :sswitch_24
    const-string v1, "updateAssetView"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1d

    goto :goto_f

    :cond_1d
    move v4, v8

    :cond_1e
    :goto_10
    packed-switch v4, :pswitch_data_5

    goto :goto_11

    :pswitch_1b
    check-cast v0, LBg;

    invoke-interface {v0, p1}, LBg;->destroyAd(Landroid/view/View;)V

    goto :goto_11

    :pswitch_1c
    check-cast v0, LBg;

    invoke-interface {v0, p1}, LBg;->renderNativeAd(Landroid/view/View;)V

    goto :goto_11

    :pswitch_1d
    check-cast v0, LBg;

    invoke-interface {v0, p1}, LBg;->loadAd(Landroid/view/View;)V

    goto :goto_11

    :pswitch_1e
    check-cast v0, LBg;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v1

    invoke-interface {p3, v7}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p1, v1, v2, p2}, LBg;->updateAssetView(Landroid/view/View;DLjava/lang/String;)V

    :goto_11
    return-void

    :sswitch_25
    iget-object p3, p0, LA;->b:Ljava/lang/Object;

    check-cast p3, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    const-string v0, "destroy"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1f

    goto :goto_12

    :cond_1f
    check-cast p3, Lug;

    invoke-interface {p3, p1}, Lug;->destroy(Landroid/view/View;)V

    goto :goto_12

    :cond_20
    check-cast p3, Lug;

    invoke-interface {p3, p1}, Lug;->loadAd(Landroid/view/View;)V

    :goto_12
    return-void

    :sswitch_26
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "setNativeValue"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_21

    goto :goto_13

    :cond_21
    iget-object p2, p0, LA;->b:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/react/uimanager/BaseViewManager;

    check-cast p2, LRa;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p3

    invoke-interface {p2, p1, p3}, LRa;->setNativeValue(Landroid/view/View;Z)V

    :goto_13
    return-void

    :sswitch_27
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "setNativeRefreshing"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_22

    goto :goto_14

    :cond_22
    iget-object p2, p0, LA;->b:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/react/uimanager/BaseViewManager;

    check-cast p2, LQa;

    invoke-interface {p3, v8}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p3

    invoke-interface {p2, p1, p3}, LQa;->setNativeRefreshing(Landroid/view/View;Z)V

    :goto_14
    return-void

    :sswitch_28
    iget-object p3, p0, LA;->b:Ljava/lang/Object;

    check-cast p3, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "closeDrawer"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    const-string v0, "openDrawer"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_23

    goto :goto_15

    :cond_23
    check-cast p3, Lo9;

    invoke-interface {p3, p1}, Lo9;->openDrawer(Landroid/view/View;)V

    goto :goto_15

    :cond_24
    check-cast p3, Lo9;

    invoke-interface {p3, p1}, Lo9;->closeDrawer(Landroid/view/View;)V

    :goto_15
    return-void

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_28
        0x2 -> :sswitch_27
        0x3 -> :sswitch_26
        0x4 -> :sswitch_25
        0x5 -> :sswitch_20
        0x6 -> :sswitch_1c
        0x7 -> :sswitch_17
        0x9 -> :sswitch_13
        0xa -> :sswitch_7
        0x16 -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        -0x6d48c33e -> :sswitch_6
        -0x4bc07ee6 -> :sswitch_5
        -0x27995040 -> :sswitch_4
        0x2e3067 -> :sswitch_3
        0x5d154d8 -> :sswitch_2
        0x765074af -> :sswitch_1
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

    :sswitch_data_2
    .sparse-switch
        -0x4a012e11 -> :sswitch_12
        -0x38833526 -> :sswitch_11
        -0x37b57e67 -> :sswitch_10
        -0x2d410ecb -> :sswitch_f
        -0x12f8b743 -> :sswitch_e
        -0xfcc1405 -> :sswitch_d
        0x141096a9 -> :sswitch_c
        0x35d48587 -> :sswitch_b
        0x4c4bb389 -> :sswitch_a
        0x58d00b47 -> :sswitch_9
        0x7d7149fe -> :sswitch_8
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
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

    :sswitch_data_3
    .sparse-switch
        -0x1a91d033 -> :sswitch_16
        0x682b680b -> :sswitch_15
        0x764e9211 -> :sswitch_14
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
    .end packed-switch

    :sswitch_data_4
    .sparse-switch
        -0x37b237d3 -> :sswitch_1b
        0x348b34 -> :sswitch_1a
        0x65825f6 -> :sswitch_19
        0x6761d4f -> :sswitch_18
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
    .end packed-switch

    :sswitch_data_5
    .sparse-switch
        -0x73c1883d -> :sswitch_1f
        0x4f16f299 -> :sswitch_1e
        0x5292bdcb -> :sswitch_1d
    .end sparse-switch

    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
    .end packed-switch

    :sswitch_data_6
    .sparse-switch
        -0x69bea514 -> :sswitch_24
        -0x416ad457 -> :sswitch_23
        0xb5c5e50 -> :sswitch_22
        0x766b91bd -> :sswitch_21
    .end sparse-switch

    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
    .end packed-switch
.end method
