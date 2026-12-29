.class public LYJ0;
.super LfC1;
.source "SourceFile"


# instance fields
.field public final y:LXJ0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, LfC1;-><init>()V

    new-instance v0, LXJ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LYJ0;->y:LXJ0;

    return-void
.end method


# virtual methods
.method public final H(I)I
    .locals 3

    iget-object v0, p0, LfC1;->d:LS92;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    const-string v1, "com.facebook.react.modules.i18nmanager.I18nUtil"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    :goto_0
    return p1

    :cond_1
    const/4 p1, 0x5

    return p1

    :cond_2
    const/4 p1, 0x4

    return p1
.end method

.method public setAlignContent(Ljava/lang/String;)V
    .locals 10
    .annotation runtime LwB1;
        name = "alignContent"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x2

    if-nez p1, :cond_1

    invoke-virtual {p0, v0}, LfC1;->w(I)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/16 v2, 0x8

    const/4 v3, 0x7

    const/4 v4, 0x6

    const/4 v5, 0x5

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x1

    const/4 v9, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "space-evenly"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    move v9, v2

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "space-around"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_0

    :cond_3
    move v9, v3

    goto :goto_0

    :sswitch_2
    const-string v1, "flex-end"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    move v9, v4

    goto :goto_0

    :sswitch_3
    const-string v1, "space-between"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    move v9, v5

    goto :goto_0

    :sswitch_4
    const-string v1, "auto"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_0

    :cond_6
    move v9, v6

    goto :goto_0

    :sswitch_5
    const-string v1, "flex-start"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    move v9, v7

    goto :goto_0

    :sswitch_6
    const-string v1, "center"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_0

    :cond_8
    move v9, v0

    goto :goto_0

    :sswitch_7
    const-string v1, "baseline"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_0

    :cond_9
    move v9, v8

    goto :goto_0

    :sswitch_8
    const-string v1, "stretch"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_0

    :cond_a
    const/4 v9, 0x0

    :goto_0
    packed-switch v9, :pswitch_data_0

    const-string v1, "invalid value for alignContent: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LfC1;->w(I)V

    return-void

    :pswitch_0
    const/16 p1, 0x9

    invoke-virtual {p0, p1}, LfC1;->w(I)V

    return-void

    :pswitch_1
    invoke-virtual {p0, v2}, LfC1;->w(I)V

    return-void

    :pswitch_2
    invoke-virtual {p0, v6}, LfC1;->w(I)V

    return-void

    :pswitch_3
    invoke-virtual {p0, v3}, LfC1;->w(I)V

    return-void

    :pswitch_4
    invoke-virtual {p0, v8}, LfC1;->w(I)V

    return-void

    :pswitch_5
    invoke-virtual {p0, v0}, LfC1;->w(I)V

    return-void

    :pswitch_6
    invoke-virtual {p0, v7}, LfC1;->w(I)V

    return-void

    :pswitch_7
    invoke-virtual {p0, v4}, LfC1;->w(I)V

    return-void

    :pswitch_8
    invoke-virtual {p0, v5}, LfC1;->w(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x702b18fb -> :sswitch_8
        -0x669119bb -> :sswitch_7
        -0x514d33ab -> :sswitch_6
        -0x2c6c672 -> :sswitch_5
        0x2dddaf -> :sswitch_4
        0x1a4dda41 -> :sswitch_3
        0x67e35907 -> :sswitch_2
        0x73762c74 -> :sswitch_1
        0x7a7d46ce -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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

.method public setAlignItems(Ljava/lang/String;)V
    .locals 9
    .annotation runtime LwB1;
        name = "alignItems"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x5

    if-nez p1, :cond_1

    invoke-virtual {p0, v0}, LfC1;->x(I)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x7

    const/4 v3, 0x6

    const/4 v4, 0x4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    const/4 v8, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "space-around"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    move v8, v2

    goto :goto_0

    :sswitch_1
    const-string v1, "flex-end"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move v8, v3

    goto :goto_0

    :sswitch_2
    const-string v1, "space-between"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    move v8, v0

    goto :goto_0

    :sswitch_3
    const-string v1, "auto"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    move v8, v4

    goto :goto_0

    :sswitch_4
    const-string v1, "flex-start"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_0

    :cond_6
    move v8, v5

    goto :goto_0

    :sswitch_5
    const-string v1, "center"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    move v8, v6

    goto :goto_0

    :sswitch_6
    const-string v1, "baseline"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_0

    :cond_8
    move v8, v7

    goto :goto_0

    :sswitch_7
    const-string v1, "stretch"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_0

    :cond_9
    const/4 v8, 0x0

    :goto_0
    packed-switch v8, :pswitch_data_0

    const-string v1, "invalid value for alignItems: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LfC1;->x(I)V

    return-void

    :pswitch_0
    const/16 p1, 0x8

    invoke-virtual {p0, p1}, LfC1;->x(I)V

    return-void

    :pswitch_1
    invoke-virtual {p0, v4}, LfC1;->x(I)V

    return-void

    :pswitch_2
    invoke-virtual {p0, v2}, LfC1;->x(I)V

    return-void

    :pswitch_3
    invoke-virtual {p0, v7}, LfC1;->x(I)V

    return-void

    :pswitch_4
    invoke-virtual {p0, v6}, LfC1;->x(I)V

    return-void

    :pswitch_5
    invoke-virtual {p0, v5}, LfC1;->x(I)V

    return-void

    :pswitch_6
    invoke-virtual {p0, v3}, LfC1;->x(I)V

    return-void

    :pswitch_7
    invoke-virtual {p0, v0}, LfC1;->x(I)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x702b18fb -> :sswitch_7
        -0x669119bb -> :sswitch_6
        -0x514d33ab -> :sswitch_5
        -0x2c6c672 -> :sswitch_4
        0x2dddaf -> :sswitch_3
        0x1a4dda41 -> :sswitch_2
        0x67e35907 -> :sswitch_1
        0x73762c74 -> :sswitch_0
    .end sparse-switch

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

.method public setAlignSelf(Ljava/lang/String;)V
    .locals 9
    .annotation runtime LwB1;
        name = "alignSelf"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    if-nez p1, :cond_1

    invoke-virtual {p0, v0}, LfC1;->y(I)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x7

    const/4 v3, 0x6

    const/4 v4, 0x5

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, -0x1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "space-around"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_0

    :cond_2
    move v8, v2

    goto :goto_0

    :sswitch_1
    const-string v1, "flex-end"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move v8, v3

    goto :goto_0

    :sswitch_2
    const-string v1, "space-between"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    move v8, v4

    goto :goto_0

    :sswitch_3
    const-string v1, "auto"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    move v8, v5

    goto :goto_0

    :sswitch_4
    const-string v1, "flex-start"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_0

    :cond_6
    move v8, v6

    goto :goto_0

    :sswitch_5
    const-string v1, "center"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    move v8, v7

    goto :goto_0

    :sswitch_6
    const-string v1, "baseline"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_0

    :cond_8
    move v8, v0

    goto :goto_0

    :sswitch_7
    const-string v1, "stretch"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_0

    :cond_9
    const/4 v8, 0x0

    :goto_0
    packed-switch v8, :pswitch_data_0

    const-string v1, "invalid value for alignSelf: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LfC1;->y(I)V

    return-void

    :pswitch_0
    const/16 p1, 0x8

    invoke-virtual {p0, p1}, LfC1;->y(I)V

    return-void

    :pswitch_1
    invoke-virtual {p0, v5}, LfC1;->y(I)V

    return-void

    :pswitch_2
    invoke-virtual {p0, v2}, LfC1;->y(I)V

    return-void

    :pswitch_3
    invoke-virtual {p0, v0}, LfC1;->y(I)V

    return-void

    :pswitch_4
    invoke-virtual {p0, v7}, LfC1;->y(I)V

    return-void

    :pswitch_5
    invoke-virtual {p0, v6}, LfC1;->y(I)V

    return-void

    :pswitch_6
    invoke-virtual {p0, v3}, LfC1;->y(I)V

    return-void

    :pswitch_7
    invoke-virtual {p0, v4}, LfC1;->y(I)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x702b18fb -> :sswitch_7
        -0x669119bb -> :sswitch_6
        -0x514d33ab -> :sswitch_5
        -0x2c6c672 -> :sswitch_4
        0x2dddaf -> :sswitch_3
        0x1a4dda41 -> :sswitch_2
        0x67e35907 -> :sswitch_1
        0x73762c74 -> :sswitch_0
    .end sparse-switch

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

.method public setAspectRatio(F)V
    .locals 2
    .annotation runtime LwB1;
        defaultFloat = NaNf
        name = "aspectRatio"
    .end annotation

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetAspectRatioJNI(JF)V

    return-void
.end method

.method public setBorderWidths(IF)V
    .locals 2
    .annotation runtime LxB1;
        defaultFloat = NaNf
        names = {
            "borderWidth",
            "borderStartWidth",
            "borderEndWidth",
            "borderTopWidth",
            "borderBottomWidth",
            "borderLeftWidth",
            "borderRightWidth"
        }
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, LNo2;->a:[I

    aget p1, v0, p1

    invoke-virtual {p0, p1}, LYJ0;->H(I)I

    move-result p1

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    invoke-static {p1}, Lt92;->a(I)I

    move-result p1

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1, p2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetBorderJNI(JIF)V

    return-void
.end method

.method public setCollapsable(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "collapsable"
    .end annotation

    return-void
.end method

.method public setCollapsableChildren(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "collapsableChildren"
    .end annotation

    return-void
.end method

.method public setColumnGap(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 5
    .annotation runtime LwB1;
        name = "columnGap"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    const/4 v2, 0x0

    iget-object v3, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_2

    const/4 v4, 0x1

    if-eq v1, v4, :cond_2

    const/4 v4, 0x2

    if-eq v1, v4, :cond_1

    const/4 v4, 0x3

    if-eq v1, v4, :cond_2

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v3, v4, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetGapPercentJNI(JIF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v3, v4, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetGapJNI(JIF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setDisplay(Ljava/lang/String;)V
    .locals 4
    .annotation runtime LwB1;
        name = "display"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/4 v1, 0x1

    if-nez p1, :cond_1

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetDisplayJNI(JI)V

    return-void

    :cond_1
    const-string v2, "flex"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "none"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "invalid value for display: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "ReactNative"

    invoke-static {v2, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetDisplayJNI(JI)V

    return-void

    :cond_2
    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    const/4 p1, 0x2

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetDisplayJNI(JI)V

    return-void

    :cond_3
    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetDisplayJNI(JI)V

    return-void
.end method

.method public setFlex(F)V
    .locals 2
    .annotation runtime LwB1;
        defaultFloat = 0.0f
        name = "flex"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexJNI(JF)V

    return-void
.end method

.method public setFlexBasis(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "flexBasis"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_3

    const/4 v3, 0x1

    if-eq v1, v3, :cond_3

    const/4 v3, 0x2

    if-eq v1, v3, :cond_2

    const/4 v0, 0x3

    if-eq v1, v0, :cond_1

    goto :goto_0

    :cond_1
    iget-wide v0, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexBasisAutoJNI(J)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexBasisPercentJNI(JF)V

    goto :goto_0

    :cond_3
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexBasisJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setFlexDirection(Ljava/lang/String;)V
    .locals 5
    .annotation runtime LwB1;
        name = "flexDirection"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    if-nez p1, :cond_1

    invoke-virtual {p0, v0}, LfC1;->z(I)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "column-reverse"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    move v4, v2

    goto :goto_0

    :sswitch_1
    const-string v1, "row"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move v4, v3

    goto :goto_0

    :sswitch_2
    const-string v1, "column"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    move v4, v0

    goto :goto_0

    :sswitch_3
    const-string v1, "row-reverse"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    const/4 v4, 0x0

    :goto_0
    packed-switch v4, :pswitch_data_0

    const-string v1, "invalid value for flexDirection: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LfC1;->z(I)V

    return-void

    :pswitch_0
    invoke-virtual {p0, v3}, LfC1;->z(I)V

    return-void

    :pswitch_1
    invoke-virtual {p0, v2}, LfC1;->z(I)V

    return-void

    :pswitch_2
    invoke-virtual {p0, v0}, LfC1;->z(I)V

    return-void

    :pswitch_3
    const/4 p1, 0x4

    invoke-virtual {p0, p1}, LfC1;->z(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x565d8a11 -> :sswitch_3
        -0x50c12caa -> :sswitch_2
        0x1b9da -> :sswitch_1
        0x4bdc536b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setFlexGrow(F)V
    .locals 2
    .annotation runtime LwB1;
        defaultFloat = 0.0f
        name = "flexGrow"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexGrowJNI(JF)V

    return-void
.end method

.method public setFlexShrink(F)V
    .locals 2
    .annotation runtime LwB1;
        defaultFloat = 0.0f
        name = "flexShrink"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexShrinkJNI(JF)V

    return-void
.end method

.method public setFlexWrap(Ljava/lang/String;)V
    .locals 5
    .annotation runtime LwB1;
        name = "flexWrap"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/4 v1, 0x1

    if-nez p1, :cond_1

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexWrapJNI(JI)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v3, 0x2

    const/4 v4, -0x1

    sparse-switch v2, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v2, "wrap"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    move v4, v3

    goto :goto_0

    :sswitch_1
    const-string v2, "wrap-reverse"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    move v4, v1

    goto :goto_0

    :sswitch_2
    const-string v2, "nowrap"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_0

    :cond_4
    const/4 v4, 0x0

    :goto_0
    packed-switch v4, :pswitch_data_0

    const-string v2, "invalid value for flexWrap: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "ReactNative"

    invoke-static {v2, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexWrapJNI(JI)V

    return-void

    :pswitch_0
    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v3}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexWrapJNI(JI)V

    return-void

    :pswitch_1
    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    const/4 p1, 0x3

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexWrapJNI(JI)V

    return-void

    :pswitch_2
    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexWrapJNI(JI)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x3df6ea75 -> :sswitch_2
        -0x2cace3a1 -> :sswitch_1
        0x37d04a -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setGap(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 5
    .annotation runtime LwB1;
        name = "gap"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/4 v3, 0x2

    if-eqz v1, :cond_2

    const/4 v4, 0x1

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    const/4 v4, 0x3

    if-eq v1, v4, :cond_2

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v3, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetGapJNI(JIF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v3, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetGapJNI(JIF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setHeight(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "height"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eqz v1, :cond_3

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    iget-object v3, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eq v1, v2, :cond_2

    const/4 v0, 0x3

    if-eq v1, v0, :cond_1

    goto :goto_0

    :cond_1
    iget-wide v0, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetHeightAutoJNI(J)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetHeightPercentJNI(JF)V

    goto :goto_0

    :cond_3
    iget v0, v0, LXJ0;->b:F

    iget-object v1, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v1, v1, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetHeightJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setInset(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LwB1;
        name = "inset"
    .end annotation

    return-void
.end method

.method public setInsetBlock(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LxB1;
        names = {
            "insetBlock",
            "insetBlockEnd",
            "insetBlockStart"
        }
    .end annotation

    return-void
.end method

.method public setInsetInline(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LxB1;
        names = {
            "insetInline",
            "insetInlineEnd",
            "insetInlineStart"
        }
    .end annotation

    return-void
.end method

.method public setJustifyContent(Ljava/lang/String;)V
    .locals 7
    .annotation runtime LwB1;
        name = "justifyContent"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    if-nez p1, :cond_1

    invoke-virtual {p0, v0}, LfC1;->B(I)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "space-evenly"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    move v6, v2

    goto :goto_0

    :sswitch_1
    const-string v1, "space-around"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move v6, v3

    goto :goto_0

    :sswitch_2
    const-string v1, "flex-end"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    move v6, v4

    goto :goto_0

    :sswitch_3
    const-string v1, "space-between"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    move v6, v5

    goto :goto_0

    :sswitch_4
    const-string v1, "flex-start"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_0

    :cond_6
    move v6, v0

    goto :goto_0

    :sswitch_5
    const-string v1, "center"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    const/4 v6, 0x0

    :goto_0
    packed-switch v6, :pswitch_data_0

    const-string v1, "invalid value for justifyContent: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LfC1;->B(I)V

    return-void

    :pswitch_0
    const/4 p1, 0x6

    invoke-virtual {p0, p1}, LfC1;->B(I)V

    return-void

    :pswitch_1
    invoke-virtual {p0, v2}, LfC1;->B(I)V

    return-void

    :pswitch_2
    invoke-virtual {p0, v4}, LfC1;->B(I)V

    return-void

    :pswitch_3
    invoke-virtual {p0, v3}, LfC1;->B(I)V

    return-void

    :pswitch_4
    invoke-virtual {p0, v0}, LfC1;->B(I)V

    return-void

    :pswitch_5
    invoke-virtual {p0, v5}, LfC1;->B(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x514d33ab -> :sswitch_5
        -0x2c6c672 -> :sswitch_4
        0x1a4dda41 -> :sswitch_3
        0x67e35907 -> :sswitch_2
        0x73762c74 -> :sswitch_1
        0x7a7d46ce -> :sswitch_0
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

.method public setMarginBlock(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LxB1;
        names = {
            "marginBlock",
            "marginBlockEnd",
            "marginBlockStart"
        }
    .end annotation

    return-void
.end method

.method public setMarginInline(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LxB1;
        names = {
            "marginInline",
            "marginInlineEnd",
            "marginInlineStart"
        }
    .end annotation

    return-void
.end method

.method public setMargins(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LxB1;
        names = {
            "margin",
            "marginVertical",
            "marginHorizontal",
            "marginStart",
            "marginEnd",
            "marginTop",
            "marginBottom",
            "marginLeft",
            "marginRight"
        }
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, LNo2;->b:[I

    aget p1, v0, p1

    invoke-virtual {p0, p1}, LYJ0;->H(I)I

    move-result p1

    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p2}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eqz v1, :cond_3

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    iget-object v3, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eq v1, v2, :cond_2

    const/4 v0, 0x3

    if-eq v1, v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lt92;->a(I)I

    move-result p1

    iget-wide v0, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMarginAutoJNI(JI)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    invoke-static {p1}, Lt92;->a(I)I

    move-result p1

    iget-wide v1, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v1, v2, p1, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMarginPercentJNI(JIF)V

    goto :goto_0

    :cond_3
    iget v0, v0, LXJ0;->b:F

    invoke-virtual {p0, v0, p1}, LfC1;->C(FI)V

    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setMaxHeight(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "maxHeight"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMaxHeightPercentJNI(JF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMaxHeightJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setMaxWidth(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "maxWidth"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMaxWidthPercentJNI(JF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMaxWidthJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setMinHeight(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "minHeight"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMinHeightPercentJNI(JF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMinHeightJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setMinWidth(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "minWidth"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMinWidthPercentJNI(JF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMinWidthJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setOverflow(Ljava/lang/String;)V
    .locals 5
    .annotation runtime LwB1;
        name = "overflow"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/4 v1, 0x1

    if-nez p1, :cond_1

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetOverflowJNI(JI)V

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v3, 0x2

    const/4 v4, -0x1

    sparse-switch v2, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v2, "visible"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    move v4, v3

    goto :goto_0

    :sswitch_1
    const-string v2, "scroll"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    move v4, v1

    goto :goto_0

    :sswitch_2
    const-string v2, "hidden"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_0

    :cond_4
    const/4 v4, 0x0

    :goto_0
    packed-switch v4, :pswitch_data_0

    const-string v2, "invalid value for overflow: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "ReactNative"

    invoke-static {v2, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetOverflowJNI(JI)V

    return-void

    :pswitch_0
    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetOverflowJNI(JI)V

    return-void

    :pswitch_1
    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    const/4 p1, 0x3

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetOverflowJNI(JI)V

    return-void

    :pswitch_2
    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v3}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetOverflowJNI(JI)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x48916256 -> :sswitch_2
        -0x361a1933 -> :sswitch_1
        0x1bd1f072 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setPaddingBlock(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LxB1;
        names = {
            "paddingBlock",
            "paddingBlockEnd",
            "paddingBlockStart"
        }
    .end annotation

    return-void
.end method

.method public setPaddingInline(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LxB1;
        names = {
            "paddingInline",
            "paddingInlineEnd",
            "paddingInlineStart"
        }
    .end annotation

    return-void
.end method

.method public setPaddings(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LxB1;
        names = {
            "padding",
            "paddingVertical",
            "paddingHorizontal",
            "paddingStart",
            "paddingEnd",
            "paddingTop",
            "paddingBottom",
            "paddingLeft",
            "paddingRight"
        }
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, LNo2;->b:[I

    aget p1, v0, p1

    invoke-virtual {p0, p1}, LYJ0;->H(I)I

    move-result p1

    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p2}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eqz v1, :cond_2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-object v1, p0, LfC1;->s:[F

    aput v0, v1, p1

    invoke-static {v0}, Lbp2;->c(F)Z

    move-result v0

    xor-int/2addr v0, v2

    iget-object v1, p0, LfC1;->t:[Z

    aput-boolean v0, v1, p1

    invoke-virtual {p0}, LfC1;->F()V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    invoke-virtual {p0, v0, p1}, LfC1;->c(FI)V

    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setPosition(Ljava/lang/String;)V
    .locals 4
    .annotation runtime LwB1;
        name = "position"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/4 v1, 0x2

    if-nez p1, :cond_1

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPositionTypeJNI(JI)V

    return-void

    :cond_1
    const-string v2, "relative"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "absolute"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "invalid value for position: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "ReactNative"

    invoke-static {v2, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPositionTypeJNI(JI)V

    return-void

    :cond_2
    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    const/4 p1, 0x3

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPositionTypeJNI(JI)V

    return-void

    :cond_3
    iget-wide v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result p1

    invoke-static {v2, v3, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPositionTypeJNI(JI)V

    return-void
.end method

.method public setPositionValues(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LxB1;
        names = {
            "start",
            "end",
            "left",
            "right",
            "top",
            "bottom"
        }
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x6

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    aget p1, v0, p1

    invoke-virtual {p0, p1}, LYJ0;->H(I)I

    move-result p1

    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p2}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_2

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    invoke-static {p1}, Lt92;->a(I)I

    move-result p1

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v1, v2, p1, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPositionPercentJNI(JIF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    invoke-static {p1}, Lt92;->a(I)I

    move-result p1

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v1, v2, p1, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPositionJNI(JIF)V

    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void

    :array_0
    .array-data 4
        0x4
        0x5
        0x0
        0x2
        0x1
        0x3
    .end array-data
.end method

.method public setRowGap(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 5
    .annotation runtime LwB1;
        name = "rowGap"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    iget-object v2, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_2

    const/4 v4, 0x2

    if-eq v1, v4, :cond_1

    const/4 v4, 0x3

    if-eq v1, v4, :cond_2

    goto :goto_0

    :cond_1
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v3, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetGapPercentJNI(JIF)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v3, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetGapJNI(JIF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method

.method public setShouldNotifyOnLayout(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "onLayout"
    .end annotation

    iput-boolean p1, p0, LfC1;->e:Z

    return-void
.end method

.method public setShouldNotifyPointerEnter(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "onPointerEnter"
    .end annotation

    return-void
.end method

.method public setShouldNotifyPointerLeave(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "onPointerLeave"
    .end annotation

    return-void
.end method

.method public setShouldNotifyPointerMove(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "onPointerMove"
    .end annotation

    return-void
.end method

.method public setWidth(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime LwB1;
        name = "width"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LYJ0;->y:LXJ0;

    invoke-virtual {v0, p1}, LXJ0;->a(Lcom/facebook/react/bridge/Dynamic;)V

    iget v1, v0, LXJ0;->a:I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eqz v1, :cond_3

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    iget-object v3, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eq v1, v2, :cond_2

    const/4 v0, 0x3

    if-eq v1, v0, :cond_1

    goto :goto_0

    :cond_1
    iget-wide v0, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetWidthAutoJNI(J)V

    goto :goto_0

    :cond_2
    iget v0, v0, LXJ0;->b:F

    iget-wide v1, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetWidthPercentJNI(JF)V

    goto :goto_0

    :cond_3
    iget v0, v0, LXJ0;->b:F

    iget-object v1, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v1, v1, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetWidthJNI(JF)V

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    return-void
.end method
