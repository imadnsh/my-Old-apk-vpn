.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a3\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a6\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000cj\u0002`\u000fH\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001aE\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162 \u0010\u001c\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018j\u0002`\u001bH\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a!\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0008\u0010!\u001a\u0004\u0018\u00010\u001fH\u0002\u00a2\u0006\u0004\u0008#\u0010$\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006%"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerElement;",
        "element",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "WheelPickerContent",
        "(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "visualValue",
        "",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "assets",
        "Lzz;",
        "resolveColorValue",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "stringId",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
        "item",
        "Lkotlin/Function2;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "Lcom/adapty/ui/internal/ui/element/ResolveText;",
        "resolveTextFn",
        "resolveItemLabel",
        "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/WheelPickerItem;LIe0;LXB;I)Ljava/lang/String;",
        "",
        "itemValue",
        "bindingValue",
        "",
        "matchesValue",
        "(Ljava/lang/Object;Ljava/lang/Object;)Z",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final WheelPickerContent(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p4

    move-object/from16 v4, p3

    check-cast v4, LfC;

    const v5, -0x7e68e425

    invoke-virtual {v4, v5}, LfC;->a0(I)LfC;

    and-int/lit8 v5, v3, 0xe

    if-nez v5, :cond_1

    invoke-virtual {v4, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v3

    goto :goto_1

    :cond_1
    move v5, v3

    :goto_1
    and-int/lit8 v6, v3, 0x70

    if-nez v6, :cond_3

    invoke-virtual {v4, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v5, v6

    :cond_3
    and-int/lit16 v6, v3, 0x380

    if-nez v6, :cond_5

    invoke-virtual {v4, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v5, v6

    :cond_5
    and-int/lit16 v5, v5, 0x2db

    const/16 v6, 0x92

    if-ne v5, v6, :cond_7

    invoke-virtual {v4}, LfC;->A()Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v4}, LfC;->R()V

    goto/16 :goto_16

    :cond_7
    :goto_4
    const/4 v5, 0x0

    invoke-static {v4, v5}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v6

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v7

    invoke-virtual {v4, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-static {v4, v5}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveAssets(LXB;I)Ljava/util/Map;

    move-result-object v8

    invoke-static {v4, v5}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getResolveText(LXB;I)LIe0;

    move-result-object v9

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getDataSource$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;

    move-result-object v10

    invoke-virtual {v4, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_8

    sget-object v10, LWB;->a:LZ81;

    if-ne v11, v10, :cond_9

    :cond_8
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getDataSource$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;

    move-result-object v10

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;->generateItems$adapty_ui_release()Ljava/util/List;

    move-result-object v11

    invoke-virtual {v4, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v11, Ljava/util/List;

    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_b

    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v4

    if-nez v4, :cond_a

    goto/16 :goto_17

    :cond_a
    new-instance v5, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$1;

    invoke-direct {v5, v0, v1, v2, v3}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$1;-><init>(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;I)V

    iput-object v5, v4, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_b
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v10

    const/16 v12, 0x40

    invoke-static {v6, v10, v4, v12}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    move v13, v5

    :goto_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_d

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->getValue()Ljava/lang/Object;

    move-result-object v14

    invoke-static {v14, v6}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;->matchesValue(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_c

    goto :goto_6

    :cond_c
    add-int/lit8 v13, v13, 0x1

    goto :goto_5

    :cond_d
    const/4 v13, -0x1

    :goto_6
    if-gez v13, :cond_e

    move v13, v5

    :cond_e
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getTextAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v6

    const v10, -0x4f62a65

    invoke-virtual {v4, v10}, LfC;->Z(I)V

    if-nez v6, :cond_f

    const/4 v6, 0x0

    goto :goto_7

    :cond_f
    sget-object v14, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    const/16 v15, 0x1c8

    invoke-virtual {v14, v6, v8, v4, v15}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v6

    :goto_7
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    if-eqz v6, :cond_10

    invoke-virtual {v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v14

    if-eqz v14, :cond_10

    iget-wide v14, v14, Lzz;->a:J

    goto :goto_8

    :cond_10
    sget-object v14, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->getTextColor-0d7_KjU()J

    move-result-wide v14

    :goto_8
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getSelectedColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v10

    const/16 v5, 0x48

    invoke-static {v10, v8, v4, v5}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;->resolveColorValue(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;

    move-result-object v10

    if-eqz v10, :cond_11

    move/from16 v18, v13

    :goto_9
    iget-wide v12, v10, Lzz;->a:J

    goto :goto_b

    :cond_11
    move/from16 v18, v13

    if-eqz v6, :cond_12

    invoke-virtual {v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v10

    goto :goto_a

    :cond_12
    const/4 v10, 0x0

    :goto_a
    if-eqz v10, :cond_13

    goto :goto_9

    :cond_13
    sget-object v10, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->getSelectedTextColor-0d7_KjU()J

    move-result-wide v12

    :goto_b
    if-eqz v6, :cond_14

    invoke-virtual {v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getBackgroundColor-QN2ZGVo()Lzz;

    move-result-object v10

    goto :goto_c

    :cond_14
    const/4 v10, 0x0

    :goto_c
    if-eqz v6, :cond_15

    invoke-virtual {v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v19

    :goto_d
    move-object/from16 v20, v6

    goto :goto_e

    :cond_15
    const/16 v19, 0x0

    goto :goto_d

    :goto_e
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getIndicatorColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v6

    invoke-static {v6, v8, v4, v5}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;->resolveColorValue(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;

    move-result-object v5

    if-eqz v5, :cond_16

    iget-wide v5, v5, Lzz;->a:J

    goto :goto_f

    :cond_16
    sget-object v5, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->getIndicatorColor-0d7_KjU()J

    move-result-wide v5

    :goto_f
    if-eqz v20, :cond_17

    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v8

    goto :goto_10

    :cond_17
    const/4 v8, 0x0

    :goto_10
    if-eqz v20, :cond_18

    invoke-virtual/range {v20 .. v20}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v20

    if-eqz v20, :cond_18

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Float;->floatValue()F

    move-result v20

    :goto_11
    move-wide/from16 v21, v5

    move-wide/from16 v23, v12

    move/from16 v5, v20

    goto :goto_12

    :cond_18
    const/high16 v20, 0x41800000    # 16.0f

    goto :goto_11

    :goto_12
    const-wide v12, 0x100000000L

    invoke-static {v5, v12, v13}, LyB2;->Q(FJ)J

    move-result-wide v5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getIndicatorCornerRadius$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v12

    if-eqz v12, :cond_19

    invoke-virtual {v12}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getTopLeft()F

    move-result v13

    move-wide/from16 v25, v5

    invoke-virtual {v12}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getTopRight()F

    move-result v5

    invoke-virtual {v12}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getBottomRight()F

    move-result v6

    invoke-virtual {v12}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getBottomLeft()F

    move-result v12

    invoke-static {v13, v5, v6, v12}, LTJ1;->b(FFFF)LSJ1;

    move-result-object v5

    goto :goto_13

    :cond_19
    move-wide/from16 v25, v5

    const/high16 v5, 0x41000000    # 8.0f

    invoke-static {v5}, LTJ1;->a(F)LSJ1;

    move-result-object v5

    :goto_13
    const v6, -0x4f62697

    invoke-virtual {v4, v6}, LfC;->Z(I)V

    move-object v6, v11

    check-cast v6, Ljava/lang/Iterable;

    new-instance v12, Ljava/util/ArrayList;

    const/16 v13, 0xa

    invoke-static {v6, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_14
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_1b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;

    move-object/from16 p3, v5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getStringId$adapty_ui_release()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v5

    move-object/from16 v20, v6

    const/16 v6, 0x40

    invoke-static {v5, v13, v9, v4, v6}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;->resolveItemLabel(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/WheelPickerItem;LIe0;LXB;I)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_1a

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->getLabel()Ljava/lang/String;

    move-result-object v5

    :cond_1a
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v5, p3

    move-object/from16 v6, v20

    goto :goto_14

    :cond_1b
    move-object/from16 p3, v5

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    sget-object v6, LyV0;->b:LDn;

    invoke-static {v5, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    move-object/from16 v20, v8

    iget-wide v8, v4, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v4, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    move-object/from16 v16, v10

    iget-boolean v10, v4, LfC;->S:Z

    if-eqz v10, :cond_1c

    invoke-virtual {v4, v13}, LfC;->k(Lte0;)V

    goto :goto_15

    :cond_1c
    invoke-virtual {v4}, LfC;->m0()V

    :goto_15
    sget-object v10, LTB;->f:LAb;

    invoke-static {v4, v5, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v4, v8, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->g:LAb;

    iget-boolean v8, v4, LfC;->S:Z

    if-nez v8, :cond_1d

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1e

    :cond_1d
    invoke-static {v6, v4, v6, v5}, LLz;->s(ILfC;ILAb;)V

    :cond_1e
    sget-object v5, LTB;->d:LAb;

    invoke-static {v4, v9, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v6, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;

    invoke-direct {v6, v11, v1, v0, v7}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object v5

    invoke-virtual {v4, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getItemHeightDp$adapty_ui_release()F

    move-result v9

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getVisibleItems$adapty_ui_release()I

    move-result v10

    move/from16 v5, v18

    move-wide/from16 v17, v21

    move-wide/from16 v21, v25

    const/16 v25, 0x0

    const/16 v26, 0x8

    const/4 v7, 0x0

    move-wide/from16 v27, v23

    move-object/from16 v23, v4

    move-object v4, v12

    move-wide v11, v14

    move-wide/from16 v13, v27

    const/16 v24, 0x8

    move-object/from16 v15, v16

    move-object/from16 v16, v19

    move-object/from16 v19, p3

    invoke-static/range {v4 .. v26}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    move-object/from16 v4, v23

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    :goto_16
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v4

    if-nez v4, :cond_1f

    :goto_17
    return-void

    :cond_1f
    new-instance v5, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$3;

    invoke-direct {v5, v0, v1, v2, v3}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$3;-><init>(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;I)V

    iput-object v5, v4, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static final synthetic access$WheelPickerContent(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;->WheelPickerContent(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    return-void
.end method

.method private static final matchesValue(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 5

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    return v2

    :cond_1
    instance-of v1, p0, Ljava/lang/Number;

    if-eqz v1, :cond_3

    instance-of v1, p1, Ljava/lang/Number;

    if-eqz v1, :cond_3

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v3

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p0

    cmpg-double p0, v3, p0

    if-nez p0, :cond_2

    return v2

    :cond_2
    return v0

    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private static final resolveColorValue(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lzz;"
        }
    .end annotation

    check-cast p2, LfC;

    const p3, -0x47325bf0

    invoke-virtual {p2, p3}, LfC;->Z(I)V

    const/4 p3, 0x0

    const/4 v0, 0x0

    if-nez p0, :cond_0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v1

    invoke-static {v1, p2, p3}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0

    :cond_1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_3
    move-object v2, v0

    :goto_0
    check-cast v2, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v2, :cond_4

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0

    :cond_4
    sget-object p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget p0, p0, v2

    const/4 v2, 0x1

    if-eq p0, v2, :cond_d

    const/4 v3, 0x2

    if-ne p0, v3, :cond_c

    const p0, -0x779cd2cb

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    const p0, -0x4792b755

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    const/16 p0, 0x188

    invoke-static {p1, v1, v2, p2, p0}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    if-eqz v2, :cond_6

    instance-of v4, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v4, :cond_5

    move-object v2, v0

    :cond_5
    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_1

    :cond_6
    move-object v2, v0

    :goto_1
    invoke-static {p1, v1, p3, p2, p0}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    if-eqz p0, :cond_8

    instance-of p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez p1, :cond_7

    move-object p0, v0

    :cond_7
    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_2

    :cond_8
    move-object p0, v0

    :goto_2
    if-eqz v2, :cond_9

    if-eqz p0, :cond_9

    new-instance p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p1, v2, p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_3

    :cond_9
    if-eqz p0, :cond_a

    new-instance p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p1, p0, v0, v3, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_3

    :cond_a
    move-object p1, v0

    :goto_3
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz p0, :cond_b

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result p0

    invoke-static {p0}, LyB2;->e(I)J

    move-result-wide p0

    new-instance v0, Lzz;

    invoke-direct {v0, p0, p1}, Lzz;-><init>(J)V

    :cond_b
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    goto :goto_4

    :cond_c
    const p0, -0x779cf170

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_d
    const p0, -0x779cd367

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    invoke-virtual {p2, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_e

    sget-object p0, LWB;->a:LZ81;

    if-ne p1, p0, :cond_f

    :cond_e
    invoke-static {v1}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, LyB2;->e(I)J

    move-result-wide p0

    new-instance v0, Lzz;

    invoke-direct {v0, p0, p1}, Lzz;-><init>(J)V

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object p1, v0

    :cond_f
    check-cast p1, Lzz;

    iget-wide p0, p1, Lzz;->a:J

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    new-instance v0, Lzz;

    invoke-direct {v0, p0, p1}, Lzz;-><init>(J)V

    :goto_4
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0
.end method

.method private static final resolveItemLabel(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/WheelPickerItem;LIe0;LXB;I)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/text/StringId;",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
            "LIe0;",
            "LXB;",
            "I)",
            "Ljava/lang/String;"
        }
    .end annotation

    check-cast p3, LfC;

    const v0, -0xd9bfb3c

    invoke-virtual {p3, v0}, LfC;->Z(I)V

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->getStringId()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v0

    const v1, 0x2a85cf73

    invoke-virtual {p3, v1}, LfC;->Z(I)V

    instance-of v1, v0, Lcom/adapty/ui/internal/text/StringId$Str;

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    check-cast v0, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/text/StringId$Str;->getTagValues$adapty_ui_release()Ljava/util/Map;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/util/LinkedHashMap;

    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    :goto_0
    new-instance v1, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v4, v2, v4}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string p1, "VALUE"

    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/text/StringId$Str;->getSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v0

    invoke-direct {p1, v0, p0}, Lcom/adapty/ui/internal/text/StringId$Str;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V

    and-int/lit16 p0, p4, 0x380

    or-int/lit8 p0, p0, 0x38

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {p2, p1, v4, p3, p0}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/text/StringWrapper;

    if-eqz p0, :cond_1

    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringWrapperKt;->toPlainString(Lcom/adapty/ui/internal/text/StringWrapper;)Ljava/lang/String;

    move-result-object v4

    :cond_1
    invoke-virtual {p3, v3}, LfC;->p(Z)V

    invoke-virtual {p3, v3}, LfC;->p(Z)V

    return-object v4

    :cond_2
    invoke-virtual {p3, v3}, LfC;->p(Z)V

    instance-of v0, p0, Lcom/adapty/ui/internal/text/StringId$Str;

    if-nez v0, :cond_3

    invoke-virtual {p3, v3}, LfC;->p(Z)V

    return-object v4

    :cond_3
    check-cast p0, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/StringId$Str;->getTagValues$adapty_ui_release()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {v0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    goto :goto_1

    :cond_4
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    :goto_1
    new-instance v1, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v4, v2, v4}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string p1, "WHEEL_VALUE"

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/StringId$Str;->getSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object p0

    invoke-direct {p1, p0, v0}, Lcom/adapty/ui/internal/text/StringId$Str;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V

    and-int/lit16 p0, p4, 0x380

    or-int/lit8 p0, p0, 0x38

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {p2, p1, v4, p3, p0}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/text/StringWrapper;

    if-eqz p0, :cond_5

    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringWrapperKt;->toPlainString(Lcom/adapty/ui/internal/text/StringWrapper;)Ljava/lang/String;

    move-result-object v4

    :cond_5
    invoke-virtual {p3, v3}, LfC;->p(Z)V

    return-object v4
.end method
