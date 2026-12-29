.class final Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "(LXB;I)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Lh11;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/RadialProgressElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->$modifier:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$1(Lm31;)F
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->invoke$lambda$1(Lm31;)F

    move-result p0

    return p0
.end method

.method public static final synthetic access$invoke$lambda$2(Lm31;F)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->invoke$lambda$2(Lm31;F)V

    return-void
.end method

.method private static final invoke$lambda$1(Lm31;)F
    .locals 0

    check-cast p0, LKl1;

    invoke-virtual {p0}, LKl1;->h()F

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$2(Lm31;F)V
    .locals 0

    check-cast p0, LKl1;

    invoke-virtual {p0, p1}, LKl1;->i(F)V

    return-void
.end method

.method private static final invoke$lambda$3(Ld02;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")F"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    return p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 2
    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 4
    invoke-static {v1, v2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v4

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v5

    .line 6
    check-cast v1, LfC;

    invoke-virtual {v1, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    .line 7
    move-object v11, v5

    check-cast v11, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 8
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v5

    const/16 v6, 0x40

    invoke-static {v4, v5, v1, v6}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsFloat(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    goto :goto_1

    :cond_2
    move v4, v5

    .line 9
    :goto_1
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getMax$adapty_ui_release()F

    move-result v6

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getMin$adapty_ui_release()F

    move-result v7

    sub-float/2addr v6, v7

    cmpl-float v7, v6, v5

    if-lez v7, :cond_3

    .line 10
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getMin$adapty_ui_release()F

    move-result v7

    sub-float v7, v4, v7

    div-float/2addr v7, v6

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v7, v5, v6}, Lfk0;->q(FFF)F

    move-result v5

    .line 11
    :cond_3
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getSkipAnimationOnOverflow$adapty_ui_release()Z

    move-result v6

    const/4 v14, 0x1

    if-eqz v6, :cond_5

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getMin$adapty_ui_release()F

    move-result v6

    cmpg-float v6, v4, v6

    if-ltz v6, :cond_4

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getMax$adapty_ui_release()F

    move-result v6

    cmpl-float v6, v4, v6

    if-lez v6, :cond_5

    :cond_4
    move v12, v14

    goto :goto_2

    :cond_5
    move v12, v2

    .line 12
    :goto_2
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    .line 13
    sget-object v15, LWB;->a:LZ81;

    if-ne v6, v15, :cond_6

    .line 14
    new-instance v6, LKl1;

    invoke-direct {v6, v4}, LKl1;-><init>(F)V

    .line 15
    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 16
    :cond_6
    move-object v7, v6

    check-cast v7, Lm31;

    if-eqz v12, :cond_7

    .line 17
    new-instance v6, LNW1;

    .line 18
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    goto :goto_3

    .line 19
    :cond_7
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getDurationMillis$adapty_ui_release()I

    move-result v6

    .line 20
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v8

    invoke-static {v8}, Lcom/adapty/ui/internal/ui/attributes/AnimationKt;->toEasing(Lcom/adapty/ui/internal/ui/attributes/Interpolator;)LNY;

    move-result-object v8

    .line 21
    invoke-static {v6, v2, v8, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v6

    .line 22
    :goto_3
    const-string v8, "radial_progress"

    const/16 v9, 0xc40

    .line 23
    invoke-static {v5, v6, v8, v1, v9}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object v5

    .line 24
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    filled-new-array/range {v6 .. v11}, [Ljava/lang/Object;

    move-result-object v6

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    move v9, v2

    move/from16 v16, v9

    :goto_4
    const/4 v3, 0x6

    if-ge v9, v3, :cond_8

    .line 25
    aget-object v3, v6, v9

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int v16, v16, v3

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    .line 26
    :cond_8
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v16, :cond_a

    if-ne v3, v15, :cond_9

    goto :goto_5

    :cond_9
    move-object v6, v3

    move-object v3, v13

    goto :goto_6

    .line 27
    :cond_a
    :goto_5
    new-instance v6, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$1$1;

    move-object v3, v13

    const/4 v13, 0x0

    move v9, v12

    move-object v12, v7

    move v7, v4

    invoke-direct/range {v6 .. v13}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$1$1;-><init>(FLcom/adapty/ui/internal/ui/element/RadialProgressElement;ZLkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lm31;LyF;)V

    .line 28
    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 29
    :goto_6
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 30
    invoke-static {v1, v3, v6}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 31
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v3

    const v4, 0x35dd10f2

    .line 32
    invoke-static {v1, v4, v3, v1, v2}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v4

    const/4 v6, 0x0

    if-nez v4, :cond_b

    :goto_7
    move-object v4, v6

    goto/16 :goto_e

    .line 33
    :cond_b
    invoke-virtual {v3}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 34
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    .line 35
    invoke-virtual {v8}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v8

    invoke-interface {v8, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_c

    goto :goto_8

    :cond_d
    move-object v7, v6

    :goto_8
    check-cast v7, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v7, :cond_e

    const/4 v3, -0x1

    goto :goto_9

    :cond_e
    sget-object v3, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v3, v3, v7

    :goto_9
    if-eq v3, v14, :cond_16

    const/4 v7, 0x2

    if-eq v3, v7, :cond_f

    const v3, -0x60dd23f5

    .line 36
    invoke-virtual {v1, v3}, LfC;->Z(I)V

    .line 37
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    goto :goto_7

    :cond_f
    const v3, 0x2e6c7a8f

    const v7, -0x4792b755

    .line 38
    invoke-static {v1, v3, v1, v2, v7}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v3

    const/16 v7, 0x188

    .line 39
    invoke-static {v3, v4, v14, v1, v7}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v8

    if-eqz v8, :cond_11

    instance-of v9, v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v9, :cond_10

    move-object v8, v6

    :cond_10
    check-cast v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_a

    :cond_11
    move-object v8, v6

    .line 40
    :goto_a
    invoke-static {v3, v4, v2, v1, v7}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    if-eqz v3, :cond_13

    instance-of v4, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v4, :cond_12

    move-object v3, v6

    :cond_12
    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_b

    :cond_13
    move-object v3, v6

    :goto_b
    if-eqz v8, :cond_14

    if-eqz v3, :cond_14

    .line 41
    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v4, v8, v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_c

    :cond_14
    if-eqz v3, :cond_15

    .line 42
    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const/4 v7, 0x2

    invoke-direct {v4, v3, v6, v7, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_c

    :cond_15
    move-object v4, v6

    .line 43
    :goto_c
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    .line 44
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    goto :goto_e

    :cond_16
    const v3, 0x2e6c79e3

    .line 45
    invoke-virtual {v1, v3}, LfC;->Z(I)V

    .line 46
    invoke-virtual {v1, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    .line 47
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_17

    if-ne v7, v15, :cond_19

    .line 48
    :cond_17
    new-instance v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v7, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v4}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v4

    const/4 v8, 0x2

    invoke-direct {v7, v4, v6, v8, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v3, v7, v6, v8, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 49
    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v4, :cond_18

    move-object v7, v3

    goto :goto_d

    :cond_18
    move-object v7, v6

    .line 50
    :goto_d
    invoke-virtual {v1, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 51
    :cond_19
    move-object v4, v7

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    .line 52
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    .line 53
    :goto_e
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    if-eqz v4, :cond_1b

    .line 54
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v3, :cond_1a

    move-object v3, v4

    goto :goto_f

    :cond_1a
    move-object v3, v6

    :goto_f
    if-eqz v3, :cond_1b

    .line 55
    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object v3

    if-eqz v3, :cond_1b

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v7

    :goto_10
    move-wide/from16 v17, v7

    goto :goto_11

    .line 56
    :cond_1b
    sget-wide v7, Lzz;->f:J

    goto :goto_10

    :goto_11
    if-eqz v4, :cond_1d

    .line 57
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v3, :cond_1c

    move-object v3, v4

    goto :goto_12

    :cond_1c
    move-object v3, v6

    :goto_12
    if-eqz v3, :cond_1d

    .line 58
    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object v3

    if-eqz v3, :cond_1d

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object v3

    move-object/from16 v16, v3

    goto :goto_13

    :cond_1d
    move-object/from16 v16, v6

    :goto_13
    if-eqz v4, :cond_1e

    .line 59
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v3, :cond_1e

    move-object v13, v4

    goto :goto_14

    :cond_1e
    move-object v13, v6

    .line 60
    :goto_14
    sget-object v3, LP8;->b:LD02;

    .line 61
    invoke-virtual {v1, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    .line 62
    move-object v14, v3

    check-cast v14, Landroid/content/Context;

    .line 63
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getSweepAngle$adapty_ui_release()F

    move-result v3

    invoke-static {v5}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->invoke$lambda$3(Ld02;)F

    move-result v4

    mul-float v12, v3, v4

    .line 64
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getClockwise$adapty_ui_release()Z

    move-result v3

    if-eqz v3, :cond_1f

    move v15, v12

    goto :goto_15

    :cond_1f
    neg-float v3, v12

    move v15, v3

    .line 65
    :goto_15
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getThickness$adapty_ui_release()Ljava/lang/Float;

    move-result-object v10

    .line 66
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getClip$adapty_ui_release()Z

    move-result v3

    if-eqz v3, :cond_20

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->$modifier:Lh11;

    invoke-static {v3}, LR81;->t(Lh11;)Lh11;

    move-result-object v3

    goto :goto_16

    :cond_20
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->$modifier:Lh11;

    .line 67
    :goto_16
    sget-object v4, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    .line 68
    new-instance v9, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-direct/range {v9 .. v18}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;-><init>(Ljava/lang/Float;Lcom/adapty/ui/internal/ui/element/RadialProgressElement;FLcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Landroid/content/Context;FLRq;J)V

    invoke-static {v9, v3, v1, v2}, LYI;->a(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    return-void
.end method
