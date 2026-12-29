.class public final Lyy;
.super LA;
.source "SourceFile"


# virtual methods
.method public final R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "contentInsetBottom"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_1
    const-string v1, "applyWorkaroundForContentInsetHitTestBug"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x1

    goto :goto_0

    :sswitch_2
    const-string v1, "contentInsetTop"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    move v3, v2

    :goto_0
    const-wide/high16 v4, 0x7ff8000000000000L    # Double.NaN

    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LAy;

    if-nez p3, :cond_3

    goto :goto_1

    :cond_3
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    :goto_1
    invoke-interface {v0, p1, v4, v5}, LAy;->setContentInsetBottom(Landroid/view/View;D)V

    return-void

    :pswitch_1
    check-cast v0, LAy;

    if-nez p3, :cond_4

    goto :goto_2

    :cond_4
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_2
    invoke-interface {v0, p1, v2}, LAy;->setApplyWorkaroundForContentInsetHitTestBug(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LAy;

    if-nez p3, :cond_5

    goto :goto_3

    :cond_5
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    :goto_3
    invoke-interface {v0, p1, v4, v5}, LAy;->setContentInsetTop(Landroid/view/View;D)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4f3e796f -> :sswitch_2
        -0x96f0bf0 -> :sswitch_1
        0x2a16fb6f -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
