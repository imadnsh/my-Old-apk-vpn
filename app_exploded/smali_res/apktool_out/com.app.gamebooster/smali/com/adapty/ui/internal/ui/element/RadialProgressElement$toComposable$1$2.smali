.class final Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $currentSweep:F

.field final synthetic $directedSweep:F

.field final synthetic $fillBrush:LRq;

.field final synthetic $fillColor:J

.field final synthetic $fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $thicknessDp:Ljava/lang/Float;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;


# direct methods
.method public constructor <init>(Ljava/lang/Float;Lcom/adapty/ui/internal/ui/element/RadialProgressElement;FLcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Landroid/content/Context;FLRq;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Float;",
            "Lcom/adapty/ui/internal/ui/element/RadialProgressElement;",
            "F",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
            ">;",
            "Landroid/content/Context;",
            "F",
            "LRq;",
            "J)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$thicknessDp:Ljava/lang/Float;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$currentSweep:F

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$context:Landroid/content/Context;

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillBrush:LRq;

    iput-wide p8, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillColor:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LIW;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->invoke(LIW;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LIW;)V
    .locals 19

    move-object/from16 v0, p0

    const-string v1, "$this$Canvas"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {v2}, LIW;->b()J

    move-result-wide v3

    const/16 v1, 0x20

    shr-long/2addr v3, v1

    long-to-int v3, v3

    .line 3
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    .line 4
    invoke-interface {v2}, LIW;->b()J

    move-result-wide v4

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    long-to-int v4, v4

    .line 5
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 6
    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v3

    .line 7
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$thicknessDp:Ljava/lang/Float;

    const/4 v5, 0x0

    const/high16 v8, 0x40000000    # 2.0f

    if-eqz v4, :cond_7

    .line 8
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    invoke-interface {v2}, LcR;->getDensity()F

    move-result v9

    mul-float v11, v9, v4

    sub-float/2addr v3, v11

    const/4 v4, 0x0

    cmpg-float v4, v3, v4

    if-gtz v4, :cond_0

    return-void

    .line 9
    :cond_0
    invoke-interface {v2}, LIW;->b()J

    move-result-wide v9

    shr-long/2addr v9, v1

    long-to-int v4, v9

    .line 10
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    sub-float/2addr v4, v3

    div-float/2addr v4, v8

    .line 11
    invoke-interface {v2}, LIW;->b()J

    move-result-wide v9

    and-long/2addr v9, v6

    long-to-int v9, v9

    .line 12
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    sub-float/2addr v9, v3

    div-float/2addr v9, v8

    .line 13
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v12, v4

    .line 14
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v8, v4

    shl-long/2addr v12, v1

    and-long/2addr v8, v6

    or-long/2addr v8, v12

    .line 15
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getRoundedCaps$adapty_ui_release()Z

    move-result v4

    const/16 v16, 0x0

    const/4 v10, 0x1

    if-eqz v4, :cond_1

    iget v4, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$currentSweep:F

    const/high16 v12, 0x43b40000    # 360.0f

    cmpg-float v4, v4, v12

    if-gez v4, :cond_1

    move v13, v10

    goto :goto_0

    :cond_1
    move/from16 v13, v16

    .line 16
    :goto_0
    new-instance v12, LF12;

    const/4 v14, 0x0

    const/16 v15, 0x1a

    move v4, v10

    move-object v10, v12

    const/4 v12, 0x0

    invoke-direct/range {v10 .. v15}, LF12;-><init>(FFIII)V

    .line 17
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    if-eqz v12, :cond_2

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$context:Landroid/content/Context;

    invoke-interface {v2}, LIW;->b()J

    move-result-wide v14

    invoke-static {v12, v5, v14, v15}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill-cSwnlzA(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Landroid/content/Context;J)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;

    move-result-object v5

    :cond_2
    if-eqz v5, :cond_4

    .line 18
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    if-ne v13, v4, :cond_3

    move/from16 v16, v4

    :cond_3
    iget v10, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    move v7, v3

    move-object v4, v5

    move-wide v5, v8

    move v8, v11

    move/from16 v9, v16

    move-object/from16 v3, p1

    invoke-static/range {v2 .. v10}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->access$drawArcWithImageFill-JHbHoSQ(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFFZF)V

    return-void

    :cond_4
    move-wide/from16 v17, v8

    move v8, v11

    move-wide v11, v6

    move-wide/from16 v5, v17

    .line 19
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillBrush:LRq;

    if-eqz v2, :cond_6

    move-object v7, v2

    .line 20
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    if-ne v13, v4, :cond_5

    move v9, v4

    goto :goto_1

    :cond_5
    move/from16 v9, v16

    :goto_1
    iget v10, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    move-object v4, v7

    move v7, v3

    move-object/from16 v3, p1

    invoke-static/range {v2 .. v10}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->access$drawArcWithBrushFill-JHbHoSQ(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;LIW;LRq;JFFZF)V

    return-void

    :cond_6
    move v7, v3

    .line 21
    iget-wide v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillColor:J

    .line 22
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getStartAngle$adapty_ui_release()F

    move-result v2

    move-wide v8, v5

    .line 23
    iget v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    .line 24
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v13, v5

    .line 25
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    move v7, v1

    move v15, v2

    int-to-long v1, v5

    shl-long/2addr v13, v7

    and-long/2addr v1, v11

    or-long/2addr v1, v13

    const/4 v7, 0x0

    move-object v12, v10

    move v5, v15

    move-wide v10, v1

    move-object/from16 v2, p1

    .line 26
    invoke-interface/range {v2 .. v12}, LIW;->s(JFFZJJLJW;)V

    return-void

    :cond_7
    move-wide v11, v6

    move v7, v1

    .line 27
    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v1

    shr-long/2addr v1, v7

    long-to-int v1, v1

    .line 28
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    sub-float/2addr v1, v3

    div-float/2addr v1, v8

    .line 29
    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v9

    and-long/2addr v9, v11

    long-to-int v2, v9

    .line 30
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sub-float/2addr v2, v3

    div-float/2addr v2, v8

    .line 31
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v8, v1

    .line 32
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    shl-long/2addr v8, v7

    and-long/2addr v1, v11

    or-long/2addr v8, v1

    .line 33
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    if-eqz v1, :cond_8

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$context:Landroid/content/Context;

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v4

    invoke-static {v1, v2, v4, v5}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill-cSwnlzA(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Landroid/content/Context;J)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;

    move-result-object v5

    :cond_8
    move-object v4, v5

    if-eqz v4, :cond_9

    .line 34
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    move-wide v5, v8

    iget v8, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    move v7, v3

    move-object/from16 v3, p1

    invoke-static/range {v2 .. v8}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->access$drawDiscWithImageFill-38CYSgM(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFF)V

    return-void

    :cond_9
    move v1, v3

    move-wide v5, v8

    .line 35
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillBrush:LRq;

    sget-object v10, LG70;->a:LG70;

    if-eqz v3, :cond_a

    .line 36
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getStartAngle$adapty_ui_release()F

    move-result v4

    move-wide v8, v5

    .line 37
    iget v5, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    .line 38
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v13, v2

    .line 39
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    shl-long v6, v13, v7

    and-long/2addr v1, v11

    or-long/2addr v1, v6

    move-wide v6, v8

    move-wide v8, v1

    move-object/from16 v2, p1

    .line 40
    invoke-interface/range {v2 .. v10}, LIW;->U(LRq;FFJJLJW;)V

    return-void

    .line 41
    :cond_a
    iget-wide v3, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$fillColor:J

    .line 42
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->getStartAngle$adapty_ui_release()F

    move-result v2

    move-wide v8, v5

    .line 43
    iget v6, v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1$2;->$directedSweep:F

    .line 44
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v13, v5

    .line 45
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    move v5, v7

    move-wide v15, v8

    int-to-long v7, v1

    shl-long/2addr v13, v5

    and-long/2addr v7, v11

    or-long/2addr v7, v13

    move-object v12, v10

    move-wide v10, v7

    const/4 v7, 0x1

    move v5, v2

    move-wide v8, v15

    move-object/from16 v2, p1

    .line 46
    invoke-interface/range {v2 .. v12}, LIW;->s(JFFZJJLJW;)V

    return-void
.end method
