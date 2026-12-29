.class public final Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0010\u0010\u0003\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u0001H\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a1\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\t2\u000c\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0001\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a!\u0010\u000e\u001a\u00020\r2\u0010\u0010\u0003\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a/\u0010\u000e\u001a\u00020\r2\u000c\u0010\u0010\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00022\u0010\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u0012\u001a:\u0010\u0016\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00020\u0001\"\u0006\u0008\u0000\u0010\u0013\u0018\u0001*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0082\u0008\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a+\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00020\u0001*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180\u00020\u0001H\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aM\u0010 \u001a\u0008\u0012\u0004\u0012\u00028\u00000\t\"\u0004\u0008\u0000\u0010\u00132\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u001c\u001a\u00028\u00002\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0008\u0001\u0012\u00020\u001e0\u001dH\u0003\u00a2\u0006\u0004\u0008 \u0010!\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\" \u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010#\" \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\'\u0012\u0004\u0012\u00020(0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010#\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006*"
    }
    d2 = {
        "Lh11;",
        "",
        "Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "animations",
        "applyAnimations",
        "(Lh11;Ljava/util/List;LXB;I)Lh11;",
        "animation",
        "Lzz;",
        "staticColor",
        "Ld02;",
        "animateBackgroundColor-RPmYEkk",
        "(Lcom/adapty/ui/internal/ui/attributes/Animation;JLXB;I)Ld02;",
        "animateBackgroundColor",
        "",
        "totalDurationMillis",
        "(Ljava/util/List;)J",
        "bgAnim",
        "contentAnims",
        "(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)J",
        "T",
        "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;",
        "role",
        "filterByRole",
        "(Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;)Ljava/util/List;",
        "Lcom/adapty/ui/internal/ui/attributes/Offset;",
        "Lcom/adapty/ui/internal/ui/attributes/DpOffset;",
        "mapToDpOffset",
        "(Ljava/util/List;LXB;I)Ljava/util/List;",
        "initialValue",
        "Lmf2;",
        "Lpd;",
        "converter",
        "rememberAnimatedNavigatorValue",
        "(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;",
        "OffsetVectorConverter",
        "Lmf2;",
        "Lcom/adapty/ui/internal/ui/attributes/Scale;",
        "Lod;",
        "ScaleVectorConverter",
        "Lcom/adapty/ui/internal/ui/attributes/Rotation;",
        "Lnd;",
        "RotationVectorConverter",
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


# static fields
.field private static final OffsetVectorConverter:Lmf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lmf2;"
        }
    .end annotation
.end field

.field private static final RotationVectorConverter:Lmf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lmf2;"
        }
    .end annotation
.end field

.field private static final ScaleVectorConverter:Lmf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lmf2;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$OffsetVectorConverter$1;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$OffsetVectorConverter$1;

    sget-object v1, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$OffsetVectorConverter$2;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$OffsetVectorConverter$2;

    new-instance v2, Lnf2;

    invoke-direct {v2, v0, v1}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    sput-object v2, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->OffsetVectorConverter:Lmf2;

    sget-object v0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$1;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$1;

    sget-object v1, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;

    new-instance v2, Lnf2;

    invoke-direct {v2, v0, v1}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    sput-object v2, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->ScaleVectorConverter:Lmf2;

    sget-object v0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$RotationVectorConverter$1;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$RotationVectorConverter$1;

    sget-object v1, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$RotationVectorConverter$2;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$RotationVectorConverter$2;

    new-instance v2, Lnf2;

    invoke-direct {v2, v0, v1}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    sput-object v2, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->RotationVectorConverter:Lmf2;

    return-void
.end method

.method public static final animateBackgroundColor-RPmYEkk(Lcom/adapty/ui/internal/ui/attributes/Animation;JLXB;I)Ld02;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;J",
            "LXB;",
            "I)",
            "Ld02;"
        }
    .end annotation

    move-wide/from16 v0, p1

    move-object/from16 v2, p3

    check-cast v2, LfC;

    const v3, 0x320f7e35

    invoke-virtual {v2, v3}, LfC;->Z(I)V

    const v3, -0x2dfe84e4

    invoke-virtual {v2, v3}, LfC;->Z(I)V

    sget-object v3, LWB;->a:LZ81;

    const/4 v4, 0x0

    if-nez p0, :cond_2

    new-instance v5, Lzz;

    invoke-direct {v5, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual {v2, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_0

    if-ne v6, v3, :cond_1

    :cond_0
    new-instance v3, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$1$1;

    invoke-direct {v3, v0, v1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$1$1;-><init>(J)V

    invoke-static {v3}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    invoke-virtual {v2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v6, Ld02;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v6

    :cond_2
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v5

    sget-object v6, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eq v5, v6, :cond_30

    const/4 v8, 0x2

    if-eq v5, v8, :cond_5

    const v5, -0x2dfe805d

    invoke-virtual {v2, v5}, LfC;->Z(I)V

    new-instance v5, Lzz;

    invoke-direct {v5, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual {v2, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_3

    if-ne v6, v3, :cond_4

    :cond_3
    new-instance v3, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$3$1;

    invoke-direct {v3, v0, v1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$3$1;-><init>(J)V

    invoke-static {v3}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    invoke-virtual {v2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v6, Ld02;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v6

    :cond_5
    const v5, -0x2dfe8269

    invoke-virtual {v2, v5}, LfC;->Z(I)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v5

    instance-of v9, v5, Lcom/adapty/ui/internal/utils/VisualValue;

    if-eqz v9, :cond_6

    check-cast v5, Lcom/adapty/ui/internal/utils/VisualValue;

    goto :goto_0

    :cond_6
    move-object v5, v7

    :goto_0
    const v9, -0x2dfe822c

    invoke-virtual {v2, v9}, LfC;->Z(I)V

    const v9, 0x2e6c79e3

    const/16 v10, 0x188

    const v11, -0x4792b755

    const v12, 0x2e6c7a8f

    const v13, -0x60dd23f5

    const v15, 0x35dd10f2

    if-nez v5, :cond_7

    move-object v11, v7

    goto/16 :goto_a

    :cond_7
    invoke-static {v2, v15, v5, v2, v4}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v14

    if-nez v14, :cond_8

    :goto_1
    move-object v11, v7

    goto/16 :goto_9

    :cond_8
    invoke-virtual {v5}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v16

    check-cast v17, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v15

    invoke-interface {v15, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Boolean;

    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    if-eqz v15, :cond_9

    goto :goto_3

    :cond_9
    const v15, 0x35dd10f2

    goto :goto_2

    :cond_a
    move-object/from16 v16, v7

    :goto_3
    check-cast v16, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v16, :cond_b

    const/4 v5, -0x1

    goto :goto_4

    :cond_b
    sget-object v5, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    move-result v15

    aget v5, v5, v15

    :goto_4
    if-eq v5, v6, :cond_13

    if-eq v5, v8, :cond_c

    invoke-virtual {v2, v13}, LfC;->Z(I)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    goto :goto_1

    :cond_c
    invoke-static {v2, v12, v2, v4, v11}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v5

    invoke-static {v5, v14, v6, v2, v10}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v15

    if-eqz v15, :cond_e

    instance-of v11, v15, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v11, :cond_d

    move-object v15, v7

    :cond_d
    check-cast v15, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_5

    :cond_e
    move-object v15, v7

    :goto_5
    invoke-static {v5, v14, v4, v2, v10}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    if-eqz v5, :cond_10

    instance-of v11, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v11, :cond_f

    move-object v5, v7

    :cond_f
    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_6

    :cond_10
    move-object v5, v7

    :goto_6
    if-eqz v15, :cond_11

    if-eqz v5, :cond_11

    new-instance v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v11, v15, v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_7

    :cond_11
    if-eqz v5, :cond_12

    new-instance v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v11, v5, v7, v8, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_7

    :cond_12
    move-object v11, v7

    :goto_7
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    goto :goto_9

    :cond_13
    invoke-virtual {v2, v9}, LfC;->Z(I)V

    invoke-virtual {v2, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v5, :cond_14

    if-ne v11, v3, :cond_16

    :cond_14
    new-instance v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v14}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v14

    invoke-direct {v11, v14, v7, v8, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v5, v11, v7, v8, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v11

    instance-of v11, v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v11, :cond_15

    move-object v11, v5

    goto :goto_8

    :cond_15
    move-object v11, v7

    :goto_8
    invoke-virtual {v2, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    :goto_9
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    :goto_a
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    if-eqz v11, :cond_18

    invoke-virtual {v11}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    instance-of v5, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v5, :cond_17

    goto :goto_b

    :cond_17
    move-object v11, v7

    :goto_b
    if-eqz v11, :cond_18

    invoke-static {v11}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object v5

    if-eqz v5, :cond_18

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v14

    new-instance v5, Lzz;

    invoke-direct {v5, v14, v15}, Lzz;-><init>(J)V

    goto :goto_c

    :cond_18
    move-object v5, v7

    :goto_c
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v11

    instance-of v14, v11, Lcom/adapty/ui/internal/utils/VisualValue;

    if-eqz v14, :cond_19

    check-cast v11, Lcom/adapty/ui/internal/utils/VisualValue;

    goto :goto_d

    :cond_19
    move-object v11, v7

    :goto_d
    const v14, -0x2dfe818d

    invoke-virtual {v2, v14}, LfC;->Z(I)V

    if-nez v11, :cond_1a

    move-object v8, v7

    goto/16 :goto_17

    :cond_1a
    const v14, 0x35dd10f2

    invoke-static {v2, v14, v11, v2, v4}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v14

    if-nez v14, :cond_1b

    :goto_e
    move-object v8, v7

    goto/16 :goto_16

    :cond_1b
    invoke-virtual {v11}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v11

    check-cast v11, Ljava/lang/Iterable;

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_f
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_1d

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v17, v15

    check-cast v17, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v9

    invoke-interface {v9, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_1c

    goto :goto_10

    :cond_1c
    const v9, 0x2e6c79e3

    goto :goto_f

    :cond_1d
    move-object v15, v7

    :goto_10
    check-cast v15, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v15, :cond_1e

    const/4 v9, -0x1

    goto :goto_11

    :cond_1e
    sget-object v9, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    aget v9, v9, v11

    :goto_11
    if-eq v9, v6, :cond_26

    if-eq v9, v8, :cond_1f

    invoke-virtual {v2, v13}, LfC;->Z(I)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    goto :goto_e

    :cond_1f
    const v9, -0x4792b755

    invoke-static {v2, v12, v2, v4, v9}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v9

    invoke-static {v9, v14, v6, v2, v10}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v6

    if-eqz v6, :cond_21

    instance-of v11, v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v11, :cond_20

    move-object v6, v7

    :cond_20
    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_12

    :cond_21
    move-object v6, v7

    :goto_12
    invoke-static {v9, v14, v4, v2, v10}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v9

    if-eqz v9, :cond_23

    instance-of v10, v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v10, :cond_22

    move-object v9, v7

    :cond_22
    check-cast v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_13

    :cond_23
    move-object v9, v7

    :goto_13
    if-eqz v6, :cond_24

    if-eqz v9, :cond_24

    new-instance v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v8, v6, v9}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_14

    :cond_24
    if-eqz v9, :cond_25

    new-instance v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v6, v9, v7, v8, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v8, v6

    goto :goto_14

    :cond_25
    move-object v8, v7

    :goto_14
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    goto :goto_16

    :cond_26
    const v6, 0x2e6c79e3

    invoke-virtual {v2, v6}, LfC;->Z(I)V

    invoke-virtual {v2, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v6, :cond_27

    if-ne v9, v3, :cond_29

    :cond_27
    new-instance v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v14}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v10

    invoke-direct {v9, v10, v7, v8, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v6, v9, v7, v8, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v8

    instance-of v8, v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v8, :cond_28

    move-object v9, v6

    goto :goto_15

    :cond_28
    move-object v9, v7

    :goto_15
    invoke-virtual {v2, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_29
    move-object v8, v9

    check-cast v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    :goto_16
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    :goto_17
    invoke-virtual {v2, v4}, LfC;->p(Z)V

    if-eqz v8, :cond_2b

    invoke-virtual {v8}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v6

    instance-of v6, v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v6, :cond_2a

    goto :goto_18

    :cond_2a
    move-object v8, v7

    :goto_18
    if-eqz v8, :cond_2b

    invoke-static {v8}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object v6

    if-eqz v6, :cond_2b

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v6

    new-instance v8, Lzz;

    invoke-direct {v8, v6, v7}, Lzz;-><init>(J)V

    move-object v7, v8

    :cond_2b
    if-eqz v5, :cond_2d

    if-nez v7, :cond_2c

    goto :goto_19

    :cond_2c
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v5, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    goto/16 :goto_1b

    :cond_2d
    :goto_19
    new-instance v5, Lzz;

    invoke-direct {v5, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual {v2, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_2e

    if-ne v6, v3, :cond_2f

    :cond_2e
    new-instance v3, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$2$1;

    invoke-direct {v3, v0, v1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$2$1;-><init>(J)V

    invoke-static {v3}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    invoke-virtual {v2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2f
    check-cast v6, Ld02;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v6

    :cond_30
    const v5, -0x2dfe8421

    invoke-virtual {v2, v5}, LfC;->Z(I)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/lang/Float;

    if-eqz v6, :cond_31

    check-cast v5, Ljava/lang/Float;

    goto :goto_1a

    :cond_31
    move-object v5, v7

    :goto_1a
    const v6, -0x2dfe8402

    invoke-virtual {v2, v6}, LfC;->Z(I)V

    if-nez v5, :cond_34

    new-instance v5, Lzz;

    invoke-direct {v5, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual {v2, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_32

    if-ne v6, v3, :cond_33

    :cond_32
    new-instance v3, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$startAlpha$1$1;

    invoke-direct {v3, v0, v1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$startAlpha$1$1;-><init>(J)V

    invoke-static {v3}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    invoke-virtual {v2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_33
    check-cast v6, Ld02;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v6

    :cond_34
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v6

    instance-of v8, v6, Ljava/lang/Float;

    if-eqz v8, :cond_35

    move-object v7, v6

    check-cast v7, Ljava/lang/Float;

    :cond_35
    if-nez v7, :cond_38

    new-instance v5, Lzz;

    invoke-direct {v5, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual {v2, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_36

    if-ne v6, v3, :cond_37

    :cond_36
    new-instance v3, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$endAlpha$1$1;

    invoke-direct {v3, v0, v1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$endAlpha$1$1;-><init>(J)V

    invoke-static {v3}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    invoke-virtual {v2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_37
    check-cast v6, Ld02;

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v6

    :cond_38
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v3

    invoke-static {v0, v1}, Lzz;->d(J)F

    move-result v6

    mul-float/2addr v6, v5

    invoke-static {v6, v0, v1}, Lzz;->b(FJ)J

    move-result-wide v5

    new-instance v7, Lzz;

    invoke-direct {v7, v5, v6}, Lzz;-><init>(J)V

    invoke-static {v0, v1}, Lzz;->d(J)F

    move-result v5

    mul-float/2addr v5, v3

    invoke-static {v5, v0, v1}, Lzz;->b(FJ)J

    move-result-wide v0

    new-instance v3, Lzz;

    invoke-direct {v3, v0, v1}, Lzz;-><init>(J)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v7, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    :goto_1b
    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Lzz;

    iget-wide v5, v1, Lzz;->a:J

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    new-instance v7, Lcom/adapty/ui/internal/ui/attributes/Animation;

    new-instance v8, Lzz;

    invoke-direct {v8, v5, v6}, Lzz;-><init>(J)V

    new-instance v9, Lzz;

    invoke-direct {v9, v0, v1}, Lzz;-><init>(J)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v10

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v11

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatDelayMillis()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getPingPongDelayMillis()I

    move-result v13

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v15

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v16

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v17

    invoke-direct/range {v7 .. v17}, Lcom/adapty/ui/internal/ui/attributes/Animation;-><init>(Ljava/lang/Object;Ljava/lang/Object;IIIILcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;ILcom/adapty/ui/internal/ui/attributes/Animation$Role;)V

    invoke-static {v7}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Lzz;

    invoke-direct {v1, v5, v6}, Lzz;-><init>(J)V

    sget-object v3, LPz;->e:LXI1;

    sget-object v5, Li3;->E:Li3;

    new-instance v6, Lt7;

    const/16 v7, 0xc

    invoke-direct {v6, v3, v7}, Lt7;-><init>(Ljava/lang/Object;I)V

    new-instance v3, Lnf2;

    invoke-direct {v3, v5, v6}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    const/16 v5, 0x200

    invoke-static {v0, v1, v3, v2, v5}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->rememberAnimatedNavigatorValue(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;

    move-result-object v0

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v0
.end method

.method public static final applyAnimations(Lh11;Ljava/util/List;LXB;I)Lh11;
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh11;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;",
            "LXB;",
            "I)",
            "Lh11;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "<this>"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "animations"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v10, p2

    check-cast v10, LfC;

    const v2, 0x34afc146

    invoke-virtual {v10, v2}, LfC;->Z(I)V

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v11, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v10, v11}, LfC;->p(Z)V

    return-object v0

    :cond_0
    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;->Opacity:Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    check-cast v1, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v7

    if-ne v7, v2, :cond_1

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v7

    instance-of v7, v7, Ljava/lang/Float;

    if-eqz v7, :cond_1

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v6

    instance-of v6, v6, Ljava/lang/Float;

    if-eqz v6, :cond_1

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;->Offset:Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_3
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v8

    if-ne v8, v2, :cond_3

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Lcom/adapty/ui/internal/ui/attributes/Offset;

    if-eqz v8, :cond_3

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v7

    instance-of v7, v7, Lcom/adapty/ui/internal/ui/attributes/Offset;

    if-eqz v7, :cond_3

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;->Scale:Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_5
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v9

    if-ne v9, v2, :cond_5

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v9

    instance-of v9, v9, Lcom/adapty/ui/internal/ui/attributes/Scale;

    if-eqz v9, :cond_5

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Lcom/adapty/ui/internal/ui/attributes/Scale;

    if-eqz v8, :cond_5

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;->Rotation:Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v9

    if-ne v9, v2, :cond_7

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v9

    instance-of v9, v9, Lcom/adapty/ui/internal/ui/attributes/Rotation;

    if-eqz v9, :cond_7

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Lcom/adapty/ui/internal/ui/attributes/Rotation;

    if-eqz v8, :cond_7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    invoke-static {v3}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/Animation;

    const/high16 v12, 0x3f800000    # 1.0f

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    goto :goto_4

    :cond_9
    move v1, v12

    :goto_4
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    sget-object v2, Lsh0;->b:Lnf2;

    const/16 v7, 0x208

    invoke-static {v3, v1, v2, v10, v7}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->rememberAnimatedNavigatorValue(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;

    move-result-object v1

    const/16 v2, 0x8

    invoke-static {v4, v10, v2}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->mapToDpOffset(Ljava/util/List;LXB;I)Ljava/util/List;

    move-result-object v3

    invoke-static {v4}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/Offset;

    if-eqz v4, :cond_a

    invoke-static {v4, v10, v2}, Lcom/adapty/ui/internal/ui/attributes/OffsetKt;->asDpOffset(Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    move-result-object v2

    if-nez v2, :cond_b

    :cond_a
    new-instance v2, Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    const/4 v4, 0x0

    invoke-direct {v2, v4, v4}, Lcom/adapty/ui/internal/ui/attributes/DpOffset;-><init>(FF)V

    :cond_b
    sget-object v4, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->OffsetVectorConverter:Lmf2;

    invoke-static {v3, v2, v4, v10, v7}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->rememberAnimatedNavigatorValue(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;

    move-result-object v13

    invoke-static {v5}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Scale;

    if-nez v2, :cond_d

    :cond_c
    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/Scale;->Companion:Lcom/adapty/ui/internal/ui/attributes/Scale$Companion;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale$Companion;->getDefault()Lcom/adapty/ui/internal/ui/attributes/Scale;

    move-result-object v2

    :cond_d
    sget-object v3, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->ScaleVectorConverter:Lmf2;

    invoke-static {v5, v2, v3, v10, v7}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->rememberAnimatedNavigatorValue(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;

    move-result-object v2

    invoke-static {v6}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-eqz v3, :cond_e

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Rotation;

    if-nez v3, :cond_f

    :cond_e
    sget-object v3, Lcom/adapty/ui/internal/ui/attributes/Rotation;->Companion:Lcom/adapty/ui/internal/ui/attributes/Rotation$Companion;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Rotation$Companion;->getDefault()Lcom/adapty/ui/internal/ui/attributes/Rotation;

    move-result-object v3

    :cond_f
    sget-object v4, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->RotationVectorConverter:Lmf2;

    invoke-static {v6, v3, v4, v10, v7}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->rememberAnimatedNavigatorValue(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;

    move-result-object v3

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v14, v3

    check-cast v14, Lcom/adapty/ui/internal/ui/attributes/Rotation;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Scale;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v18

    sget-object v1, LTC;->n:LD02;

    invoke-virtual {v10, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    move-object v15, v1

    check-cast v15, LbJ0;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/Rotation;->getAnchor()Lcom/adapty/ui/internal/ui/attributes/Point;

    move-result-object v1

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getAnchor()Lcom/adapty/ui/internal/ui/attributes/Point;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getX()F

    move-result v1

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getY()F

    move-result v3

    cmpg-float v1, v1, v3

    if-nez v1, :cond_10

    invoke-static {v14, v15}, Lcom/adapty/ui/internal/ui/attributes/RotationKt;->degreesIn(Lcom/adapty/ui/internal/ui/attributes/Rotation;LbJ0;)F

    move-result v5

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/Rotation;->getAnchor()Lcom/adapty/ui/internal/ui/attributes/Point;

    move-result-object v1

    invoke-static {v1, v15}, Lcom/adapty/ui/internal/ui/attributes/RotationKt;->asTransformOrigin(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J

    move-result-wide v6

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getX()F

    move-result v1

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getY()F

    move-result v2

    const/4 v8, 0x0

    const v9, 0x1fafc

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v9}, LCg2;->X(Lh11;FFFFFJLAS1;I)Lh11;

    move-result-object v0

    goto :goto_5

    :cond_10
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getX()F

    move-result v1

    move-object v0, v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getY()F

    move-result v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Scale;->getAnchor()Lcom/adapty/ui/internal/ui/attributes/Point;

    move-result-object v0

    invoke-static {v0, v15}, Lcom/adapty/ui/internal/ui/attributes/RotationKt;->asTransformOrigin(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J

    move-result-wide v6

    const/4 v8, 0x0

    const v9, 0x1fbfc

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v9}, LCg2;->X(Lh11;FFFFFJLAS1;I)Lh11;

    move-result-object v19

    invoke-static {v14, v15}, Lcom/adapty/ui/internal/ui/attributes/RotationKt;->degreesIn(Lcom/adapty/ui/internal/ui/attributes/Rotation;LbJ0;)F

    move-result v24

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/Rotation;->getAnchor()Lcom/adapty/ui/internal/ui/attributes/Point;

    move-result-object v0

    invoke-static {v0, v15}, Lcom/adapty/ui/internal/ui/attributes/RotationKt;->asTransformOrigin(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J

    move-result-wide v25

    const/16 v27, 0x0

    const v28, 0x1faff

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    invoke-static/range {v19 .. v28}, LCg2;->X(Lh11;FFFFFJLAS1;I)Lh11;

    move-result-object v0

    :goto_5
    invoke-virtual {v10, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_11

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_12

    :cond_11
    new-instance v2, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$applyAnimations$2$1;

    invoke-direct {v2, v13}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$applyAnimations$2$1;-><init>(Ld02;)V

    invoke-virtual {v10, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v2}, La61;->v0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v15

    cmpg-float v0, v18, v12

    if-nez v0, :cond_13

    goto :goto_6

    :cond_13
    const/16 v23, 0x0

    const v24, 0x1fffb

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    invoke-static/range {v15 .. v24}, LCg2;->X(Lh11;FFFFFJLAS1;I)Lh11;

    move-result-object v15

    :goto_6
    invoke-virtual {v10, v11}, LfC;->p(Z)V

    return-object v15
.end method

.method private static final filterByRole(Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;",
            "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;",
            ")",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;>;"
        }
    .end annotation

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v2

    if-eq v2, p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    invoke-static {}, Lbz0;->c0()V

    const/4 p0, 0x0

    throw p0

    :cond_1
    return-object v0
.end method

.method private static final mapToDpOffset(Ljava/util/List;LXB;I)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "Lcom/adapty/ui/internal/ui/attributes/Offset;",
            ">;>;",
            "LXB;",
            "I)",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "Lcom/adapty/ui/internal/ui/attributes/DpOffset;",
            ">;>;"
        }
    .end annotation

    move-object/from16 v0, p1

    check-cast v0, LfC;

    const v1, 0x43fd36b

    invoke-virtual {v0, v1}, LfC;->Z(I)V

    move-object/from16 v1, p0

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/Offset;

    const/16 v5, 0x8

    invoke-static {v4, v0, v5}, Lcom/adapty/ui/internal/ui/attributes/OffsetKt;->asDpOffset(Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    move-result-object v7

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/Offset;

    invoke-static {v4, v0, v5}, Lcom/adapty/ui/internal/ui/attributes/OffsetKt;->asDpOffset(Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    move-result-object v8

    new-instance v6, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v9

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v10

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatDelayMillis()I

    move-result v11

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getPingPongDelayMillis()I

    move-result v12

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v13

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v14

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v15

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v16

    invoke-direct/range {v6 .. v16}, Lcom/adapty/ui/internal/ui/attributes/Animation;-><init>(Ljava/lang/Object;Ljava/lang/Object;IIIILcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;ILcom/adapty/ui/internal/ui/attributes/Animation$Role;)V

    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    return-object v2
.end method

.method private static final rememberAnimatedNavigatorValue(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;>;TT;",
            "Lmf2;",
            "LXB;",
            "I)",
            "Ld02;"
        }
    .end annotation

    check-cast p3, LfC;

    const v0, 0x19e967e7

    invoke-virtual {p3, v0}, LfC;->Z(I)V

    const v0, 0x10a06408

    invoke-virtual {p3, v0}, LfC;->Z(I)V

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p0, :cond_0

    sget-object p0, LWB;->a:LZ81;

    if-ne p2, p0, :cond_1

    :cond_0
    new-instance p0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$rememberAnimatedNavigatorValue$1$1;

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$rememberAnimatedNavigatorValue$1$1;-><init>(Ljava/lang/Object;)V

    invoke-static {p0}, Lje0;->t(Lte0;)LrR;

    move-result-object p2

    invoke-virtual {p3, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p2, Ld02;

    invoke-virtual {p3, v1}, LfC;->p(Z)V

    invoke-virtual {p3, v1}, LfC;->p(Z)V

    return-object p2

    :cond_2
    invoke-virtual {p3, v1}, LfC;->p(Z)V

    shr-int/lit8 v0, p4, 0x3

    and-int/lit8 v0, v0, 0x8

    shl-int/lit8 v0, v0, 0x3

    or-int/lit16 v0, v0, 0x208

    and-int/lit8 p4, p4, 0x70

    or-int/2addr p4, v0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberAnimatedValueWithRunner(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;

    move-result-object p0

    invoke-virtual {p3, v1}, LfC;->p(Z)V

    return-object p0
.end method

.method public static final totalDurationMillis(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)J
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;)J"
        }
    .end annotation

    const-string v0, "contentAnims"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result p0

    int-to-long v2, p0

    add-long/2addr v0, v2

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    .line 4
    :goto_0
    invoke-static {p1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->totalDurationMillis(Ljava/util/List;)J

    move-result-wide p0

    .line 5
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final totalDurationMillis(Ljava/util/List;)J
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;)J"
        }
    .end annotation

    const-string v0, "animations"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    .line 2
    :cond_0
    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v0

    int-to-long v3, v0

    add-long/2addr v1, v3

    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v3

    int-to-long v3, v3

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v0

    int-to-long v5, v0

    add-long/2addr v3, v5

    cmp-long v0, v1, v3

    if-gez v0, :cond_1

    move-wide v1, v3

    goto :goto_0

    :cond_2
    return-wide v1

    :cond_3
    new-instance p0, Ljava/util/NoSuchElementException;

    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    throw p0
.end method
