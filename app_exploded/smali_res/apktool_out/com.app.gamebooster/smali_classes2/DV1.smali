.class public final LDV1;
.super LA;
.source "SourceFile"


# virtual methods
.method public final R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 4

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
    const-string v1, "colorSpace"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x5

    goto :goto_0

    :sswitch_1
    const-string v1, "debug"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v3, 0x4

    goto :goto_0

    :sswitch_2
    const-string v1, "highBitDepth"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x3

    goto :goto_0

    :sswitch_3
    const-string v1, "pointerEvents"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x2

    goto :goto_0

    :sswitch_4
    const-string v1, "androidWarmup"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v3, 0x1

    goto :goto_0

    :sswitch_5
    const-string v1, "opaque"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    move v3, v2

    :goto_0
    packed-switch v3, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    check-cast v0, LEV1;

    if-nez p3, :cond_6

    const/4 p2, 0x0

    goto :goto_1

    :cond_6
    move-object p2, p3

    check-cast p2, Ljava/lang/String;

    :goto_1
    invoke-interface {v0, p1, p2}, LEV1;->setColorSpace(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_1
    check-cast v0, LEV1;

    if-nez p3, :cond_7

    goto :goto_2

    :cond_7
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_2
    invoke-interface {v0, p1, v2}, LEV1;->setDebug(Landroid/view/View;Z)V

    return-void

    :pswitch_2
    check-cast v0, LEV1;

    if-nez p3, :cond_8

    goto :goto_3

    :cond_8
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_3
    invoke-interface {v0, p1, v2}, LEV1;->setHighBitDepth(Landroid/view/View;Z)V

    return-void

    :pswitch_3
    check-cast v0, LEV1;

    check-cast p3, Ljava/lang/String;

    invoke-interface {v0, p1, p3}, LEV1;->setPointerEvents(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :pswitch_4
    check-cast v0, LEV1;

    if-nez p3, :cond_9

    goto :goto_4

    :cond_9
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_4
    invoke-interface {v0, p1, v2}, LEV1;->setAndroidWarmup(Landroid/view/View;Z)V

    return-void

    :pswitch_5
    check-cast v0, LEV1;

    if-nez p3, :cond_a

    goto :goto_5

    :cond_a
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_5
    invoke-interface {v0, p1, v2}, LEV1;->setOpaque(Landroid/view/View;Z)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x3c3dfbdf -> :sswitch_5
        -0x370298d1 -> :sswitch_4
        -0x117e564a -> :sswitch_3
        -0x4520288 -> :sswitch_2
        0x5b09653 -> :sswitch_1
        0x4c33f763 -> :sswitch_0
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
