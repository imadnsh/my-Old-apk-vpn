.class final Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ImageElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/ImageElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/ImageElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->$modifier:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$2(LV31;)Lkotlin/Pair;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke$lambda$2(LV31;)Lkotlin/Pair;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$invoke$lambda$3(LV31;Lkotlin/Pair;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke$lambda$3(LV31;Lkotlin/Pair;)V

    return-void
.end method

.method private static final invoke$lambda$2(LV31;)Lkotlin/Pair;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lkotlin/Pair;

    return-object p0
.end method

.method private static final invoke$lambda$3(LV31;Lkotlin/Pair;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 20

    move-object/from16 v0, p0

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object/from16 v1, p1

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Lbz0;->L(LXB;)Z

    move-result v7

    .line 5
    sget-object v1, LP8;->b:LD02;

    .line 6
    move-object/from16 v3, p1

    check-cast v3, LfC;

    invoke-virtual {v3, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 7
    move-object v10, v1

    check-cast v10, Landroid/content/Context;

    .line 8
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getTint$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v1

    const v4, -0x3223496f

    invoke-virtual {v3, v4}, LfC;->Z(I)V

    if-nez v1, :cond_2

    const/4 v9, 0x0

    goto :goto_1

    :cond_2
    const/16 v5, 0x8

    invoke-static {v1, v3, v5}, Lcom/adapty/ui/internal/utils/AssetKt;->resolveColorFilter(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)LDz;

    move-result-object v1

    move-object v9, v1

    :goto_1
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 10
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v5

    const v6, 0x35dd10f2

    .line 11
    invoke-static {v3, v6, v5, v3, v1}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v8

    const/16 v12, 0x188

    const v13, -0x4792b755

    const v14, 0x2e6c7a8f

    const v15, -0x60dd23f5

    const/16 v16, -0x1

    .line 12
    sget-object v6, LWB;->a:LZ81;

    const/4 v11, 0x1

    if-nez v8, :cond_3

    const/4 v5, 0x0

    goto/16 :goto_9

    .line 13
    :cond_3
    invoke-virtual {v5}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 14
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v18, v17

    check-cast v18, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    .line 15
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    invoke-interface {v4, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_2

    :cond_5
    const/16 v17, 0x0

    :goto_2
    check-cast v17, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v17, :cond_6

    move/from16 v4, v16

    goto :goto_3

    :cond_6
    sget-object v4, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v4, v4, v5

    :goto_3
    if-eq v4, v11, :cond_e

    if-eq v4, v2, :cond_7

    .line 16
    invoke-virtual {v3, v15}, LfC;->Z(I)V

    .line 17
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    const/4 v4, 0x0

    goto/16 :goto_8

    .line 18
    :cond_7
    invoke-static {v3, v14, v3, v1, v13}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v4

    .line 19
    invoke-static {v4, v8, v11, v3, v12}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    if-eqz v5, :cond_9

    instance-of v13, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-nez v13, :cond_8

    const/4 v5, 0x0

    :cond_8
    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    goto :goto_4

    :cond_9
    const/4 v5, 0x0

    .line 20
    :goto_4
    invoke-static {v4, v8, v1, v3, v12}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    if-eqz v4, :cond_b

    instance-of v8, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-nez v8, :cond_a

    const/4 v4, 0x0

    :cond_a
    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    goto :goto_5

    :cond_b
    const/4 v4, 0x0

    :goto_5
    if-eqz v5, :cond_c

    if-eqz v4, :cond_c

    .line 21
    new-instance v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v8, v5, v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    move-object v5, v8

    goto :goto_6

    :cond_c
    if-eqz v4, :cond_d

    .line 22
    new-instance v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const/4 v8, 0x0

    invoke-direct {v5, v4, v8, v2, v8}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_6

    :cond_d
    const/4 v5, 0x0

    .line 23
    :goto_6
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 24
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    move-object v4, v5

    goto :goto_8

    :cond_e
    const v4, 0x2e6c79e3

    .line 25
    invoke-virtual {v3, v4}, LfC;->Z(I)V

    .line 26
    invoke-virtual {v3, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    .line 27
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_f

    if-ne v5, v6, :cond_11

    .line 28
    :cond_f
    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v8}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v8

    const/4 v13, 0x0

    invoke-direct {v5, v8, v13, v2, v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v4, v5, v13, v2, v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    instance-of v5, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v5, :cond_10

    goto :goto_7

    :cond_10
    const/4 v4, 0x0

    .line 30
    :goto_7
    invoke-virtual {v3, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v5, v4

    .line 31
    :cond_11
    move-object v4, v5

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    .line 32
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    :goto_8
    move-object v5, v4

    .line 33
    :goto_9
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    const v4, -0x3223491a

    .line 34
    invoke-virtual {v3, v4}, LfC;->Z(I)V

    if-nez v5, :cond_24

    .line 35
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v4

    const v8, 0x35dd10f2

    .line 36
    invoke-static {v3, v8, v4, v3, v1}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_12

    :goto_a
    const/4 v2, 0x0

    goto/16 :goto_13

    .line 37
    :cond_12
    invoke-virtual {v4}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    .line 38
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_14

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v18, v13

    check-cast v18, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    .line 39
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v12

    invoke-interface {v12, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    if-eqz v12, :cond_13

    goto :goto_c

    :cond_13
    const/16 v12, 0x188

    goto :goto_b

    :cond_14
    const/4 v13, 0x0

    :goto_c
    check-cast v13, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v13, :cond_15

    :goto_d
    move/from16 v4, v16

    goto :goto_e

    :cond_15
    sget-object v4, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    aget v16, v4, v12

    goto :goto_d

    :goto_e
    if-eq v4, v11, :cond_1d

    if-eq v4, v2, :cond_16

    .line 40
    invoke-virtual {v3, v15}, LfC;->Z(I)V

    .line 41
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    goto :goto_a

    :cond_16
    const v4, -0x4792b755

    .line 42
    invoke-static {v3, v14, v3, v1, v4}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v4

    const/16 v12, 0x188

    .line 43
    invoke-static {v4, v8, v11, v3, v12}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v11

    if-eqz v11, :cond_18

    instance-of v13, v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;

    if-nez v13, :cond_17

    const/4 v11, 0x0

    :cond_17
    check-cast v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;

    goto :goto_f

    :cond_18
    const/4 v11, 0x0

    .line 44
    :goto_f
    invoke-static {v4, v8, v1, v3, v12}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    if-eqz v4, :cond_1a

    instance-of v8, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;

    if-nez v8, :cond_19

    const/4 v4, 0x0

    :cond_19
    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;

    goto :goto_10

    :cond_1a
    const/4 v4, 0x0

    :goto_10
    if-eqz v11, :cond_1b

    if-eqz v4, :cond_1b

    .line 45
    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v2, v11, v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_11

    :cond_1b
    if-eqz v4, :cond_1c

    .line 46
    new-instance v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const/4 v13, 0x0

    invoke-direct {v8, v4, v13, v2, v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v8

    goto :goto_11

    :cond_1c
    const/4 v2, 0x0

    .line 47
    :goto_11
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 48
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    goto :goto_13

    :cond_1d
    const v4, 0x2e6c79e3

    .line 49
    invoke-virtual {v3, v4}, LfC;->Z(I)V

    .line 50
    invoke-virtual {v3, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    .line 51
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v4, :cond_1e

    if-ne v11, v6, :cond_20

    .line 52
    :cond_1e
    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v8}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v8

    const/4 v13, 0x0

    invoke-direct {v11, v8, v13, v2, v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v4, v11, v13, v2, v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 53
    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    instance-of v2, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;

    if-eqz v2, :cond_1f

    goto :goto_12

    :cond_1f
    const/4 v4, 0x0

    .line 54
    :goto_12
    invoke-virtual {v3, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v11, v4

    .line 55
    :cond_20
    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    .line 56
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 57
    :goto_13
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    if-eqz v2, :cond_24

    .line 58
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v2

    invoke-static {v2, v3, v1}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object v2

    .line 59
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 60
    invoke-virtual {v3, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v3, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v5, v8

    .line 61
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v5, :cond_21

    if-ne v8, v6, :cond_22

    .line 62
    :cond_21
    new-instance v8, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$1$1;

    const/4 v13, 0x0

    invoke-direct {v8, v4, v2, v13}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;LyF;)V

    .line 63
    invoke-virtual {v3, v8}, LfC;->j0(Ljava/lang/Object;)V

    .line 64
    :cond_22
    check-cast v8, Lkotlin/jvm/functions/Function2;

    .line 65
    invoke-static {v3, v2, v8}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 66
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->$modifier:Lh11;

    const/high16 v4, 0x3f800000    # 1.0f

    .line 67
    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v2

    .line 68
    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v2

    if-eqz v7, :cond_23

    .line 69
    sget-wide v4, Lzz;->c:J

    goto :goto_14

    .line 70
    :cond_23
    sget-wide v4, Lzz;->b:J

    .line 71
    :goto_14
    sget-object v6, LeM;->d:Lcl0;

    invoke-static {v2, v4, v5, v6}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v2

    .line 72
    invoke-static {v2, v3, v1}, Lbq;->a(Lh11;LXB;I)V

    .line 73
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    return-void

    .line 74
    :cond_24
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 75
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v6, :cond_25

    const/16 v19, 0x0

    .line 76
    invoke-static/range {v19 .. v19}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v2

    .line 77
    invoke-virtual {v3, v2}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_15

    :cond_25
    const/16 v19, 0x0

    .line 78
    :goto_15
    move-object v11, v2

    check-cast v11, LV31;

    if-eqz v5, :cond_26

    .line 79
    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v2, :cond_26

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;->getSource$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;

    move-result-object v2

    if-eqz v2, :cond_26

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-static {v4, v2}, Lcom/adapty/ui/internal/ui/element/ImageElement;->access$getKey(Lcom/adapty/ui/internal/ui/element/ImageElement;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;)Ljava/lang/String;

    move-result-object v8

    goto :goto_16

    :cond_26
    move-object/from16 v8, v19

    .line 80
    :goto_16
    invoke-virtual {v3, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    .line 81
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_27

    if-ne v4, v6, :cond_29

    :cond_27
    if-eqz v5, :cond_28

    .line 82
    invoke-static {v10, v5}, Lcom/adapty/ui/internal/utils/BitmapKt;->getImageNaturalSize(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lkotlin/Pair;

    move-result-object v4

    goto :goto_17

    :cond_28
    move-object/from16 v4, v19

    .line 83
    :goto_17
    invoke-virtual {v3, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 84
    :cond_29
    check-cast v4, Lkotlin/Pair;

    if-eqz v4, :cond_2a

    .line 85
    invoke-static {v11}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke$lambda$2(LV31;)Lkotlin/Pair;

    move-result-object v2

    if-nez v2, :cond_2a

    .line 86
    invoke-static {v11, v4}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke$lambda$3(LV31;Lkotlin/Pair;)V

    .line 87
    :cond_2a
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v2

    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FILL:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    sget-object v6, Le11;->a:Le11;

    if-ne v2, v4, :cond_2b

    goto :goto_18

    :cond_2b
    invoke-static {v6}, LR81;->t(Lh11;)Lh11;

    move-result-object v6

    .line 88
    :goto_18
    new-instance v2, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;

    .line 89
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v8

    if-ne v8, v4, :cond_2d

    :cond_2c
    move v8, v1

    goto :goto_19

    :cond_2d
    invoke-static {v11}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke$lambda$2(LV31;)Lkotlin/Pair;

    move-result-object v8

    if-eqz v8, :cond_2c

    .line 90
    iget-object v8, v8, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 91
    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    .line 92
    :goto_19
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v12}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v12

    if-ne v12, v4, :cond_2e

    goto :goto_1a

    :cond_2e
    invoke-static {v11}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke$lambda$2(LV31;)Lkotlin/Pair;

    move-result-object v4

    if-eqz v4, :cond_2f

    .line 93
    iget-object v1, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 94
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    .line 95
    :cond_2f
    :goto_1a
    invoke-direct {v2, v8, v1}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;-><init>(II)V

    invoke-interface {v6, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 96
    new-instance v4, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->$modifier:Lh11;

    invoke-direct/range {v4 .. v11}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/internal/ui/element/ImageElement;ZLh11;LDz;Landroid/content/Context;LV31;)V

    const v2, -0x2aa1c60

    invoke-static {v3, v2, v4}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v10

    const/16 v12, 0xc00

    const/4 v13, 0x6

    const/4 v9, 0x0

    move-object v8, v1

    move-object v11, v3

    .line 97
    invoke-static/range {v8 .. v13}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    return-void
.end method
