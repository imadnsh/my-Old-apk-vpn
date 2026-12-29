.class final Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/LinearProgressElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/LinearProgressElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->$modifier:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$1(Lm31;)F
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->invoke$lambda$1(Lm31;)F

    move-result p0

    return p0
.end method

.method public static final synthetic access$invoke$lambda$2(Lm31;F)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->invoke$lambda$2(Lm31;F)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$3(Ld02;)F
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->invoke$lambda$3(Ld02;)F

    move-result p0

    return p0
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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 28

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
    move-object v9, v1

    check-cast v9, LfC;

    invoke-virtual {v9, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 7
    move-object v15, v1

    check-cast v15, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 8
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v1

    const/16 v5, 0x40

    invoke-static {v4, v1, v9, v5}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsFloat(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_1

    :cond_2
    move v1, v4

    .line 9
    :goto_1
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getMax$adapty_ui_release()F

    move-result v5

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getMin$adapty_ui_release()F

    move-result v6

    sub-float/2addr v5, v6

    cmpl-float v6, v5, v4

    if-lez v6, :cond_3

    .line 10
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getMin$adapty_ui_release()F

    move-result v6

    sub-float v6, v1, v6

    div-float/2addr v6, v5

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v6, v4, v5}, Lfk0;->q(FFF)F

    move-result v4

    .line 11
    :cond_3
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getSkipAnimationOnOverflow$adapty_ui_release()Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_5

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getMin$adapty_ui_release()F

    move-result v5

    cmpg-float v5, v1, v5

    if-ltz v5, :cond_4

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getMax$adapty_ui_release()F

    move-result v5

    cmpl-float v5, v1, v5

    if-lez v5, :cond_5

    :cond_4
    move v5, v6

    goto :goto_2

    :cond_5
    move v5, v2

    .line 12
    :goto_2
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    .line 13
    sget-object v8, LWB;->a:LZ81;

    if-ne v7, v8, :cond_6

    .line 14
    new-instance v7, LKl1;

    invoke-direct {v7, v1}, LKl1;-><init>(F)V

    .line 15
    invoke-virtual {v9, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 16
    :cond_6
    move-object/from16 v16, v7

    check-cast v16, Lm31;

    if-eqz v5, :cond_7

    .line 17
    new-instance v7, LNW1;

    .line 18
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    goto :goto_3

    .line 19
    :cond_7
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getDurationMillis$adapty_ui_release()I

    move-result v7

    .line 20
    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v10

    invoke-static {v10}, Lcom/adapty/ui/internal/ui/attributes/AnimationKt;->toEasing(Lcom/adapty/ui/internal/ui/attributes/Interpolator;)LNY;

    move-result-object v10

    .line 21
    invoke-static {v7, v2, v10, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v7

    .line 22
    :goto_3
    const-string v10, "progress"

    const/16 v11, 0xc40

    .line 23
    invoke-static {v4, v7, v10, v9, v11}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object v22

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v13

    iget-object v14, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    move-object/from16 v11, v16

    filled-new-array/range {v10 .. v15}, [Ljava/lang/Object;

    move-result-object v7

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    move v10, v2

    move v11, v10

    :goto_4
    const/4 v13, 0x6

    if-ge v10, v13, :cond_8

    .line 25
    aget-object v13, v7, v10

    invoke-virtual {v9, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v11, v13

    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    .line 26
    :cond_8
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v11, :cond_9

    if-ne v7, v8, :cond_a

    .line 27
    :cond_9
    new-instance v10, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;

    const/16 v17, 0x0

    move v11, v1

    move v13, v5

    invoke-direct/range {v10 .. v17}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;-><init>(FLcom/adapty/ui/internal/ui/element/LinearProgressElement;ZLkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lm31;LyF;)V

    .line 28
    invoke-virtual {v9, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v7, v10

    .line 29
    :cond_a
    check-cast v7, Lkotlin/jvm/functions/Function2;

    .line 30
    invoke-static {v9, v4, v7}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 31
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v1

    const v4, 0x35dd10f2

    .line 32
    invoke-static {v9, v4, v1, v9, v2}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    if-nez v4, :cond_b

    :goto_5
    move-object v3, v5

    goto/16 :goto_c

    .line 33
    :cond_b
    invoke-virtual {v1}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 34
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    .line 35
    invoke-virtual {v10}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v10

    invoke-interface {v10, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_c

    goto :goto_6

    :cond_d
    move-object v7, v5

    :goto_6
    check-cast v7, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v7, :cond_e

    const/4 v1, -0x1

    goto :goto_7

    :cond_e
    sget-object v1, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v1, v1, v7

    :goto_7
    if-eq v1, v6, :cond_16

    if-eq v1, v3, :cond_f

    const v1, -0x60dd23f5

    .line 36
    invoke-virtual {v9, v1}, LfC;->Z(I)V

    .line 37
    invoke-virtual {v9, v2}, LfC;->p(Z)V

    goto :goto_5

    :cond_f
    const v1, 0x2e6c7a8f

    const v7, -0x4792b755

    .line 38
    invoke-static {v9, v1, v9, v2, v7}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v1

    const/16 v7, 0x188

    .line 39
    invoke-static {v1, v4, v6, v9, v7}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v6

    if-eqz v6, :cond_11

    instance-of v8, v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v8, :cond_10

    move-object v6, v5

    :cond_10
    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_8

    :cond_11
    move-object v6, v5

    .line 40
    :goto_8
    invoke-static {v1, v4, v2, v9, v7}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    if-eqz v1, :cond_13

    instance-of v4, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v4, :cond_12

    move-object v1, v5

    :cond_12
    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_9

    :cond_13
    move-object v1, v5

    :goto_9
    if-eqz v6, :cond_14

    if-eqz v1, :cond_14

    .line 41
    new-instance v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v3, v6, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_a

    :cond_14
    if-eqz v1, :cond_15

    .line 42
    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v4, v1, v5, v3, v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v3, v4

    goto :goto_a

    :cond_15
    move-object v3, v5

    .line 43
    :goto_a
    invoke-virtual {v9, v2}, LfC;->p(Z)V

    .line 44
    invoke-virtual {v9, v2}, LfC;->p(Z)V

    goto :goto_c

    :cond_16
    const v1, 0x2e6c79e3

    .line 45
    invoke-virtual {v9, v1}, LfC;->Z(I)V

    .line 46
    invoke-virtual {v9, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    .line 47
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v1, :cond_17

    if-ne v6, v8, :cond_19

    .line 48
    :cond_17
    new-instance v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v4}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v4

    invoke-direct {v6, v4, v5, v3, v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v1, v6, v5, v3, v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 49
    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v3, :cond_18

    move-object v6, v1

    goto :goto_b

    :cond_18
    move-object v6, v5

    .line 50
    :goto_b
    invoke-virtual {v9, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 51
    :cond_19
    move-object v3, v6

    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    .line 52
    invoke-virtual {v9, v2}, LfC;->p(Z)V

    .line 53
    :goto_c
    invoke-virtual {v9, v2}, LfC;->p(Z)V

    if-eqz v3, :cond_1b

    .line 54
    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v1, :cond_1a

    move-object v1, v3

    goto :goto_d

    :cond_1a
    move-object v1, v5

    :goto_d
    if-eqz v1, :cond_1b

    .line 55
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object v1

    if-eqz v1, :cond_1b

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v1

    .line 56
    new-instance v4, Lzz;

    invoke-direct {v4, v1, v2}, Lzz;-><init>(J)V

    move-object/from16 v26, v4

    goto :goto_e

    :cond_1b
    move-object/from16 v26, v5

    :goto_e
    if-eqz v3, :cond_1d

    .line 57
    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v1, :cond_1c

    move-object v1, v3

    goto :goto_f

    :cond_1c
    move-object v1, v5

    :goto_f
    if-eqz v1, :cond_1d

    .line 58
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object v1

    if-eqz v1, :cond_1d

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object v1

    move-object/from16 v25, v1

    goto :goto_10

    :cond_1d
    move-object/from16 v25, v5

    :goto_10
    if-eqz v3, :cond_1e

    .line 59
    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v1, :cond_1e

    move-object/from16 v18, v3

    goto :goto_11

    :cond_1e
    move-object/from16 v18, v5

    .line 60
    :goto_11
    invoke-static {v9}, Lbz0;->L(LXB;)Z

    move-result v19

    .line 61
    sget-object v1, LP8;->b:LD02;

    .line 62
    invoke-virtual {v9, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 63
    move-object/from16 v21, v1

    check-cast v21, Landroid/content/Context;

    .line 64
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getImageAspect$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt;->toComposeContentScale(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;)LcF;

    move-result-object v24

    .line 65
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getImageAspect$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v1

    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalContentAlignment()Ldv1;

    move-result-object v2

    .line 66
    invoke-virtual {v9, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp7;

    .line 67
    invoke-static {v1, v2}, Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt;->evaluateComposeImageAlignment(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lp7;)Lp7;

    move-result-object v23

    .line 68
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getCornerRadius$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v1

    if-eqz v1, :cond_1f

    .line 69
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getTopLeft()F

    move-result v2

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getTopRight()F

    move-result v3

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getBottomRight()F

    move-result v4

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getBottomLeft()F

    move-result v1

    invoke-static {v2, v3, v4, v1}, LTJ1;->b(FFFF)LSJ1;

    move-result-object v5

    :cond_1f
    move-object/from16 v27, v5

    .line 70
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->$modifier:Lh11;

    sget-object v2, Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;->INSTANCE:Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;

    invoke-interface {v1, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v6

    new-instance v17, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    move-object/from16 v20, v1

    invoke-direct/range {v17 .. v27}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;ZLcom/adapty/ui/internal/ui/element/LinearProgressElement;Landroid/content/Context;Ld02;Lp7;LcF;LRq;Lzz;LSJ1;)V

    move-object/from16 v1, v17

    const v2, -0x36a188d4    # -911218.75f

    invoke-static {v9, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v8

    const/16 v10, 0xc00

    const/4 v11, 0x6

    const/4 v7, 0x0

    invoke-static/range {v6 .. v11}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    return-void
.end method
