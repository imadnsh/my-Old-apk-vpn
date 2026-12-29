.class public final Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;
.super LqS1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/GradientProvidersKt;->createInterpolatedGradientFromAssets(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)LRq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J!\u0010\u0008\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\t"
    }
    d2 = {
        "com/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1",
        "LqS1;",
        "LoV1;",
        "size",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/Shader;",
        "createShader-uvyYCjk",
        "(J)Landroid/graphics/Shader;",
        "createShader",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $endData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

.field final synthetic $progress:F

.field final synthetic $startData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;F)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$startData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$endData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    iput p3, p0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$progress:F

    invoke-direct {p0}, LqS1;-><init>()V

    return-void
.end method


# virtual methods
.method public createShader-uvyYCjk(J)Landroid/graphics/Shader;
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$startData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;->getColor()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result v4

    invoke-static {v4}, LyB2;->e(I)J

    move-result-wide v4

    new-instance v6, Lzz;

    invoke-direct {v6, v4, v5}, Lzz;-><init>(J)V

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$endData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;->getColor()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result v5

    invoke-static {v5}, LyB2;->e(I)J

    move-result-wide v5

    new-instance v7, Lzz;

    invoke-direct {v7, v5, v6}, Lzz;-><init>(J)V

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$startData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;

    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;->getP()F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$endData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;

    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;->getP()F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_3
    iget v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$progress:F

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    new-instance v13, Ljava/util/ArrayList;

    invoke-static {v2, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v4, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(I)V

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lzz;

    iget-wide v9, v4, Lzz;->a:J

    check-cast v2, Lzz;

    iget-wide v11, v2, Lzz;->a:J

    invoke-static {v11, v12, v9, v10, v1}, LyB2;->L(JJF)J

    move-result-wide v9

    new-instance v2, Lzz;

    invoke-direct {v2, v9, v10}, Lzz;-><init>(J)V

    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_4
    iget v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$progress:F

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    new-instance v14, Ljava/util/ArrayList;

    invoke-static {v5, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-static {v6, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    move-result v5

    invoke-direct {v14, v5}, Ljava/util/ArrayList;-><init>(I)V

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    sub-float/2addr v6, v5

    mul-float/2addr v6, v1

    add-float/2addr v6, v5

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_5
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$startData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getPoints$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;->component1()F

    move-result v2

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;->component2()F

    move-result v4

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;->component3()F

    move-result v5

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;->component4()F

    move-result v1

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;->$startData:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getType$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;

    move-result-object v6

    sget-object v7, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v7, v6

    const/4 v7, 0x1

    const-wide v8, 0xffffffffL

    const/16 v10, 0x20

    if-eq v6, v7, :cond_a

    const/4 v7, 0x2

    if-eq v6, v7, :cond_7

    const/4 v1, 0x3

    if-ne v6, v1, :cond_6

    shr-long v5, p1, v10

    long-to-int v1, v5

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    mul-float/2addr v1, v2

    and-long v2, p1, v8

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    mul-float/2addr v2, v4

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    shl-long/2addr v3, v10

    and-long/2addr v1, v8

    or-long/2addr v1, v3

    invoke-static {v1, v2, v13, v14}, LFB1;->L(JLjava/util/ArrayList;Ljava/util/ArrayList;)Landroid/graphics/SweepGradient;

    move-result-object v1

    return-object v1

    :cond_6
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_7
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v6

    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    shr-long v11, p1, v10

    long-to-int v7, v11

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    mul-float/2addr v7, v2

    and-long v11, p1, v8

    long-to-int v2, v11

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    mul-float/2addr v2, v4

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v11, v4

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    move-wide v15, v8

    int-to-long v8, v2

    shl-long v10, v11, v10

    and-long v7, v8, v15

    or-long/2addr v7, v10

    invoke-static {v14, v13}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v2

    const/4 v4, 0x0

    new-array v4, v4, [Lkotlin/Pair;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lkotlin/Pair;

    mul-float/2addr v5, v6

    mul-float/2addr v1, v6

    invoke-static {v2, v5, v1}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->adjustRadialColorStops([Lkotlin/Pair;FF)Lkotlin/Pair;

    move-result-object v1

    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Pair;

    iget-object v6, v6, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v6, Lzz;

    iget-wide v9, v6, Lzz;->a:J

    new-instance v6, Lzz;

    invoke-direct {v6, v9, v10}, Lzz;-><init>(J)V

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_8
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v3, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_9
    invoke-static {v7, v8, v2, v4, v5}, LFB1;->K(JFLjava/util/ArrayList;Ljava/util/ArrayList;)Landroid/graphics/RadialGradient;

    move-result-object v1

    return-object v1

    :cond_a
    move-wide v15, v8

    shr-long v6, p1, v10

    long-to-int v3, v6

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    mul-float/2addr v6, v2

    and-long v7, p1, v15

    long-to-int v2, v7

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    mul-float/2addr v7, v4

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v8, v4

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v6, v4

    shl-long/2addr v8, v10

    and-long/2addr v6, v15

    or-long/2addr v6, v8

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    mul-float/2addr v3, v5

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    mul-float/2addr v2, v1

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    shl-long/2addr v3, v10

    and-long/2addr v1, v15

    or-long v11, v3, v1

    move-wide v9, v6

    invoke-static/range {v9 .. v14}, LFB1;->G(JJLjava/util/List;Ljava/util/List;)Landroid/graphics/LinearGradient;

    move-result-object v1

    return-object v1
.end method
