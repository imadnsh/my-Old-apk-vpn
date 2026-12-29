.class public final Lcom/adapty/ui/internal/ui/element/RadialProgressElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008$\u0008\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0008\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJI\u0010(\u001a\u00020%*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0008H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008&\u0010\'JI\u0010-\u001a\u00020%*\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0008H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008+\u0010,J9\u00101\u001a\u00020%*\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u00082\u0006\u0010$\u001a\u00020\u0008H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008/\u00100J1\u00108\u001a\u0008\u0012\u0004\u0012\u00020%072\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020%022\u0006\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00088\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010:\u001a\u0004\u0008;\u0010<R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010=\u001a\u0004\u0008>\u0010?R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010@\u001a\u0004\u0008A\u0010BR\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010C\u001a\u0004\u0008D\u0010ER\u001a\u0010\n\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010C\u001a\u0004\u0008F\u0010ER\u001a\u0010\u000c\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010G\u001a\u0004\u0008H\u0010IR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010J\u001a\u0004\u0008K\u0010LR\u001a\u0010\u000e\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010C\u001a\u0004\u0008M\u0010ER\u001a\u0010\u000f\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010C\u001a\u0004\u0008N\u0010ER\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010G\u001a\u0004\u0008O\u0010IR\u001a\u0010\u0011\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010G\u001a\u0004\u0008P\u0010IR\u001a\u0010\u0012\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010G\u001a\u0004\u0008Q\u0010IR\u001a\u0010\u0014\u001a\u00020\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010R\u001a\u0004\u0008S\u0010TR \u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010U\u001a\u0004\u0008V\u0010WR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010X\u001a\u0004\u0008Y\u0010Z\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006["
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/RadialProgressElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "assetId",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "value",
        "",
        "durationMillis",
        "",
        "min",
        "max",
        "",
        "skipAnimationOnOverflow",
        "thickness",
        "sweepAngle",
        "startAngle",
        "clockwise",
        "roundedCaps",
        "clip",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "interpolator",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "actions",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLjava/lang/Float;FFZZZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "LIW;",
        "LRq;",
        "brush",
        "Lsd1;",
        "topLeft",
        "arcSize",
        "strokeWidth",
        "roundCaps",
        "directedSweep",
        "LTi2;",
        "drawArcWithBrushFill-JHbHoSQ",
        "(LIW;LRq;JFFZF)V",
        "drawArcWithBrushFill",
        "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;",
        "imageFill",
        "drawArcWithImageFill-JHbHoSQ",
        "(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFFZF)V",
        "drawArcWithImageFill",
        "diameter",
        "drawDiscWithImageFill-38CYSgM",
        "(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFF)V",
        "drawDiscWithImageFill",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "getAssetId$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "getValue$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "I",
        "getDurationMillis$adapty_ui_release",
        "()I",
        "F",
        "getMin$adapty_ui_release",
        "()F",
        "getMax$adapty_ui_release",
        "Z",
        "getSkipAnimationOnOverflow$adapty_ui_release",
        "()Z",
        "Ljava/lang/Float;",
        "getThickness$adapty_ui_release",
        "()Ljava/lang/Float;",
        "getSweepAngle$adapty_ui_release",
        "getStartAngle$adapty_ui_release",
        "getClockwise$adapty_ui_release",
        "getRoundedCaps$adapty_ui_release",
        "getClip$adapty_ui_release",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "getInterpolator$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "Ljava/util/List;",
        "getActions$adapty_ui_release",
        "()Ljava/util/List;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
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


# static fields
.field public static final $stable:I


# instance fields
.field private final actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final assetId:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private final clip:Z

.field private final clockwise:Z

.field private final durationMillis:I

.field private final interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

.field private final max:F

.field private final min:F

.field private final roundedCaps:Z

.field private final skipAnimationOnOverflow:Z

.field private final startAngle:F

.field private final sweepAngle:F

.field private final thickness:Ljava/lang/Float;

.field private final value:Lcom/adapty/ui/internal/utils/OneWayBinding;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLjava/lang/Float;FFZZZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "IFFZ",
            "Ljava/lang/Float;",
            "FFZZZ",
            "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p13

    move-object/from16 v1, p14

    move-object/from16 v2, p15

    const-string v3, "assetId"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "value"

    invoke-static {p2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "interpolator"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "actions"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "baseProps"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->assetId:Lcom/adapty/ui/internal/utils/VisualValue;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->value:Lcom/adapty/ui/internal/utils/OneWayBinding;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->durationMillis:I

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->min:F

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->max:F

    iput-boolean p6, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->skipAnimationOnOverflow:Z

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->thickness:Ljava/lang/Float;

    iput p8, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->sweepAngle:F

    iput p9, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->startAngle:F

    iput-boolean p10, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->clockwise:Z

    iput-boolean p11, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->roundedCaps:Z

    move/from16 p1, p12

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->clip:Z

    iput-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->actions:Ljava/util/List;

    iput-object v2, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method public static final synthetic access$drawArcWithBrushFill-JHbHoSQ(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;LIW;LRq;JFFZF)V
    .locals 0

    invoke-direct/range {p0 .. p8}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->drawArcWithBrushFill-JHbHoSQ(LIW;LRq;JFFZF)V

    return-void
.end method

.method public static final synthetic access$drawArcWithImageFill-JHbHoSQ(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFFZF)V
    .locals 0

    invoke-direct/range {p0 .. p8}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->drawArcWithImageFill-JHbHoSQ(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFFZF)V

    return-void
.end method

.method public static final synthetic access$drawDiscWithImageFill-38CYSgM(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFF)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->drawDiscWithImageFill-38CYSgM(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFF)V

    return-void
.end method

.method private final drawArcWithBrushFill-JHbHoSQ(LIW;LRq;JFFZF)V
    .locals 6

    new-instance v0, Landroid/graphics/RectF;

    const/16 v1, 0x20

    shr-long v1, p3, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr p3, v3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float/2addr v1, p5

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    add-float/2addr p3, p5

    invoke-direct {v0, v2, p4, v1, p3}, Landroid/graphics/RectF;-><init>(FFFF)V

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    sget-object p4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {p3, p6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    if-eqz p7, :cond_0

    sget-object p4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    :cond_0
    new-instance p4, Landroid/graphics/Path;

    invoke-direct {p4}, Landroid/graphics/Path;-><init>()V

    iget p5, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->startAngle:F

    invoke-virtual {p4, v0, p5, p8}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    new-instance p5, Landroid/graphics/Path;

    invoke-direct {p5}, Landroid/graphics/Path;-><init>()V

    invoke-virtual {p3, p4, p5}, Landroid/graphics/Paint;->getFillPath(Landroid/graphics/Path;Landroid/graphics/Path;)Z

    invoke-static {}, Lka;->a()Lia;

    move-result-object v1

    iget-object p3, v1, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {p3, p5}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    sget-object v4, LG70;->a:LG70;

    const/16 v5, 0x34

    const/4 v3, 0x0

    move-object v0, p1

    move-object v2, p2

    invoke-static/range {v0 .. v5}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    return-void
.end method

.method private final drawArcWithImageFill-JHbHoSQ(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFFZF)V
    .locals 5

    new-instance v0, Landroid/graphics/RectF;

    const/16 v1, 0x20

    shr-long v1, p3, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr p3, v3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float/2addr v1, p5

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    add-float/2addr p3, p5

    invoke-direct {v0, v2, p4, v1, p3}, Landroid/graphics/RectF;-><init>(FFFF)V

    new-instance p3, Landroid/graphics/Paint;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getPaint()Landroid/graphics/Paint;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    sget-object p4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {p3, p6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    if-eqz p7, :cond_0

    sget-object p4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    :cond_0
    new-instance p4, Landroid/graphics/Path;

    invoke-direct {p4}, Landroid/graphics/Path;-><init>()V

    iget p5, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->startAngle:F

    invoke-virtual {p4, v0, p5, p8}, Landroid/graphics/Path;->addArc(Landroid/graphics/RectF;FF)V

    new-instance p5, Landroid/graphics/Path;

    invoke-direct {p5}, Landroid/graphics/Path;-><init>()V

    invoke-virtual {p3, p4, p5}, Landroid/graphics/Paint;->getFillPath(Landroid/graphics/Path;Landroid/graphics/Path;)Z

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object p1

    invoke-virtual {p1}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->n()V

    invoke-static {}, Lka;->a()Lia;

    move-result-object p3

    iget-object p4, p3, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {p4, p5}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-interface {p1, p3}, Ltu;->b(Lkm1;)V

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p3

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getImage()Landroid/graphics/Bitmap;

    move-result-object p4

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p5

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getPaint()Landroid/graphics/Paint;

    move-result-object p2

    invoke-virtual {p3, p4, p5, p2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    invoke-interface {p1}, Ltu;->h()V

    return-void
.end method

.method private final drawDiscWithImageFill-38CYSgM(LIW;Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;JFF)V
    .locals 5

    new-instance v0, Landroid/graphics/RectF;

    const/16 v1, 0x20

    shr-long v1, p3, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr p3, v3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    add-float/2addr v3, p5

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    add-float/2addr v4, p5

    invoke-direct {v0, v2, p4, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    invoke-static {}, Lka;->a()Lia;

    move-result-object p4

    iget-object v2, p4, Lia;->a:Landroid/graphics/Path;

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr p5, v3

    add-float/2addr v1, p5

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    add-float/2addr p3, p5

    invoke-virtual {v2, v1, p3}, Landroid/graphics/Path;->moveTo(FF)V

    iget p3, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->startAngle:F

    const/4 p5, 0x0

    invoke-virtual {v2, v0, p3, p6, p5}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    invoke-virtual {v2}, Landroid/graphics/Path;->close()V

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object p1

    invoke-virtual {p1}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->n()V

    invoke-interface {p1, p4}, Ltu;->b(Lkm1;)V

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p3

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getImage()Landroid/graphics/Bitmap;

    move-result-object p4

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p5

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getPaint()Landroid/graphics/Paint;

    move-result-object p2

    invoke-virtual {p3, p4, p5, p2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    invoke-interface {p1}, Ltu;->h()V

    return-void
.end method


# virtual methods
.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->anyLayoutVariant(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public final getActions$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->assetId:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public final getClip$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->clip:Z

    return v0
.end method

.method public final getClockwise$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->clockwise:Z

    return v0
.end method

.method public final getDurationMillis$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->durationMillis:I

    return v0
.end method

.method public final getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getMax$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->max:F

    return v0
.end method

.method public final getMin$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->min:F

    return v0
.end method

.method public final getRoundedCaps$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->roundedCaps:Z

    return v0
.end method

.method public final getSkipAnimationOnOverflow$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->skipAnimationOnOverflow:Z

    return v0
.end method

.method public final getStartAngle$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->startAngle:F

    return v0
.end method

.method public final getSweepAngle$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->sweepAngle:F

    return v0
.end method

.method public final getThickness$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->thickness:Ljava/lang/Float;

    return-object v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;->value:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/RadialProgressElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, -0x58ee956a

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInColumn(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInRow(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method
