.class public abstract Lcom/adapty/ui/internal/ui/element/BaseTextElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;,
        Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;,
        Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;,
        Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\'\u0018\u0000 @2\u00020\u0001:\u0004A@BCB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J4\u0010\u001c\u001a\u00020\u00192\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ;\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0016\u0008\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0018\u00010\u001fH\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0013\u0010\'\u001a\u00020\u000c*\u00020&H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0015\u0010*\u001a\u00020\u000c*\u0004\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008*\u0010+Jc\u00105\u001a\u00020!2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010-\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u00020.2\u0016\u0008\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020!\u0018\u00010\u001f2\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010302H\u0005\u00a2\u0006\u0004\u00085\u00106R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00107\u001a\u0004\u00088\u00109R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010:\u001a\u0004\u0008;\u0010<R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010=\u001a\u0004\u0008>\u0010?\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006D"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "textAlign",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "attributes",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "",
        "contentKey",
        "",
        "maxLines",
        "",
        "enabled",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;",
        "rememberHeightFitController",
        "(Ljava/lang/Object;Ljava/lang/Integer;ZLXB;I)Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;",
        "LW62;",
        "autoSize",
        "",
        "fontSize",
        "Landroid/graphics/Typeface;",
        "typeface",
        "LM92;",
        "defaultLineHeight-fYojcZw",
        "(LW62;FLandroid/graphics/Typeface;LXB;I)J",
        "defaultLineHeight",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "onOverflowMode",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/ui/OverflowResult;",
        "LTi2;",
        "onOverflowAtMin",
        "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;",
        "createAutoSize",
        "(FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;",
        "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;",
        "signature",
        "(Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;)I",
        "Lcom/adapty/ui/internal/text/ComposeTextAttrs;",
        "spanSignature",
        "(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)I",
        "textAttrs",
        "onOverflow",
        "Lh11;",
        "modifier",
        "Lcom/adapty/ui/internal/store/Message;",
        "dispatch",
        "Lkotlin/Function0;",
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "resolveText",
        "renderTextInternal",
        "(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "getTextAlign",
        "()Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "getAttributes",
        "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "Companion",
        "Attributes",
        "HeightFitController",
        "OnOverflowMode",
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
.field public static final $stable:I = 0x0

.field public static final Companion:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;

.field public static final DEFAULT_FONT_SIZE:F = 15.0f

.field private static final DEFAULT_TEXT_COLOR:J

.field public static final MIN_FONT_SIZE_RATIO:F = 0.1f


# instance fields
.field private final attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private final textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->Companion:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;

    sget v0, Lzz;->h:I

    sget-wide v0, Lzz;->b:J

    sput-wide v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->DEFAULT_TEXT_COLOR:J

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1

    const-string v0, "textAlign"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method public static final synthetic access$createAutoSize(Lcom/adapty/ui/internal/ui/element/BaseTextElement;FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->createAutoSize(FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getDEFAULT_TEXT_COLOR$cp()J
    .locals 2

    sget-wide v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->DEFAULT_TEXT_COLOR:J

    return-wide v0
.end method

.method private final createAutoSize(FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;->SCALE:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    if-ne p2, v0, :cond_0

    const p2, 0x3dcccccd    # 0.1f

    mul-float/2addr p2, p1

    const-wide v0, 0x100000000L

    invoke-static {p2, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide v3

    invoke-static {p1, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide v5

    const/4 v10, 0x4

    const/4 v11, 0x0

    sget-object v2, LV62;->a:LV62;

    const-wide/16 v7, 0x0

    move-object v9, p3

    invoke-static/range {v2 .. v11}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSizeKt;->ScaleDownToFit-hd-i97E$default(LV62;JJJLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public static synthetic createAutoSize$default(Lcom/adapty/ui/internal/ui/element/BaseTextElement;FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;
    .locals 0

    if-nez p5, :cond_1

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->createAutoSize(FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: createAutoSize"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private final defaultLineHeight-fYojcZw(LW62;FLandroid/graphics/Typeface;LXB;I)J
    .locals 3

    check-cast p4, LfC;

    const p5, -0x3698ef9a

    invoke-virtual {p4, p5}, LfC;->Z(I)V

    const/4 p5, 0x0

    const-wide v0, 0x100000000L

    if-eqz p1, :cond_0

    invoke-static {p2, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide p1

    invoke-virtual {p4, p5}, LfC;->p(Z)V

    return-wide p1

    :cond_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p4, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr p1, v2

    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p1, :cond_1

    sget-object p1, LWB;->a:LZ81;

    if-ne v2, p1, :cond_3

    :cond_1
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    new-instance v2, Landroid/text/TextPaint;

    invoke-direct {v2}, Landroid/text/TextPaint;-><init>()V

    mul-float/2addr p2, p1

    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    if-eqz p3, :cond_2

    invoke-virtual {v2, p3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    :cond_2
    invoke-virtual {v2}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    move-result-object p2

    iget p3, p2, Landroid/graphics/Paint$FontMetrics;->descent:F

    iget v2, p2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    sub-float/2addr p3, v2

    iget p2, p2, Landroid/graphics/Paint$FontMetrics;->leading:F

    add-float/2addr p3, p2

    div-float/2addr p3, p1

    invoke-static {p3, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide p1

    new-instance v2, LM92;

    invoke-direct {v2, p1, p2}, LM92;-><init>(J)V

    invoke-virtual {p4, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, LM92;

    iget-wide p1, v2, LM92;->a:J

    invoke-virtual {p4, p5}, LfC;->p(Z)V

    return-wide p1
.end method

.method private final rememberHeightFitController(Ljava/lang/Object;Ljava/lang/Integer;ZLXB;I)Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;
    .locals 3

    check-cast p4, LfC;

    const p5, 0x50da3693

    invoke-virtual {p4, p5}, LfC;->Z(I)V

    sget-object p5, LTC;->h:LD02;

    invoke-virtual {p4, p5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, LcR;

    invoke-interface {p5}, LcR;->d0()F

    move-result p5

    invoke-static {p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p5

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {p1, p2, p5, v0}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p5, 0x0

    move v0, p5

    move v1, v0

    :goto_0
    const/4 v2, 0x4

    if-ge v0, v2, :cond_0

    aget-object v2, p1, v0

    invoke-virtual {p4, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez v1, :cond_1

    sget-object v0, LWB;->a:LZ81;

    if-ne p1, v0, :cond_4

    :cond_1
    if-eqz p3, :cond_3

    new-instance p1, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    goto :goto_1

    :cond_2
    const p2, 0x7fffffff

    :goto_1
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;-><init>(I)V

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    :goto_2
    invoke-virtual {p4, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast p1, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-virtual {p4, p5}, LfC;->p(Z)V

    return-object p1
.end method

.method private final signature(Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;)I
    .locals 3

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->getParts()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;

    mul-int/lit8 v0, v0, 0x1f

    instance-of v2, v1, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;

    if-eqz v2, :cond_0

    check-cast v1, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;->getStr()Lcom/adapty/ui/internal/text/StringWrapper$Single;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    mul-int/lit8 v2, v2, 0x1f

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;->getStr()Lcom/adapty/ui/internal/text/StringWrapper$Single;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->spanSignature(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)I

    move-result v1

    add-int/2addr v2, v1

    goto :goto_1

    :cond_0
    instance-of v2, v1, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;

    if-eqz v2, :cond_1

    check-cast v1, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    mul-int/lit8 v2, v2, 0x1f

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->getContentSignature()I

    move-result v1

    add-int/2addr v2, v1

    :goto_1
    add-int/2addr v0, v2

    goto :goto_0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    return v0
.end method

.method private final spanSignature(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)I
    .locals 5

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-wide v1, v1, Lzz;->a:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    goto :goto_0

    :cond_1
    move v1, v0

    :goto_0
    const/16 v2, 0x1f

    add-int/2addr v1, v2

    mul-int/2addr v1, v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getBackgroundColor-QN2ZGVo()Lzz;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-wide v3, v3, Lzz;->a:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    goto :goto_1

    :cond_2
    move v3, v0

    :goto_1
    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_2

    :cond_3
    move v3, v0

    :goto_2
    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v3

    if-eqz v3, :cond_4

    iget v3, v3, Lv72;->a:I

    goto :goto_3

    :cond_4
    move v3, v0

    :goto_3
    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v3

    add-int/2addr v3, v1

    mul-int/2addr v3, v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLetterSpacing()Ljava/lang/Float;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :cond_5
    add-int/2addr v3, v0

    return v3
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

.method public final getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getTextAlign()Lcom/adapty/ui/internal/ui/attributes/TextAlign;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public final renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V
    .locals 37
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
            "Ljava/lang/Integer;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function2;",
            "LXB;",
            "II)V"
        }
    .end annotation

    move-object/from16 v2, p1

    move-object/from16 v6, p5

    move-object/from16 v8, p7

    const-string v0, "textAttrs"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textAlign"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "resolveText"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v5, p8

    check-cast v5, LfC;

    const v0, 0x580f6189

    invoke-virtual {v5, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p10, 0x20

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v0, p6

    :goto_0
    shr-int/lit8 v1, p9, 0x12

    and-int/lit8 v1, v1, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v8, v5, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Lcom/adapty/ui/internal/text/StringWrapper;

    const/4 v14, 0x0

    if-nez v9, :cond_2

    const v1, -0x2986cf01

    invoke-virtual {v5, v1}, LfC;->Z(I)V

    invoke-virtual {v5, v14}, LfC;->p(Z)V

    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v11

    if-nez v11, :cond_1

    goto/16 :goto_37

    :cond_1
    move-object v7, v0

    new-instance v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;

    move-object/from16 v1, p0

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v9, p9

    move/from16 v10, p10

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;-><init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_2
    move-object/from16 v1, p0

    move-object/from16 v15, p4

    move-object v11, v0

    move-object v0, v2

    move-object v10, v6

    instance-of v2, v9, Lcom/adapty/ui/internal/text/StringWrapper$Single;

    sget-object v12, Le11;->a:Le11;

    const/16 v6, 0x1c8

    sget-object v4, LWB;->a:LZ81;

    const/16 p8, 0x0

    if-eqz v2, :cond_22

    const v2, -0x2986ced3

    invoke-virtual {v5, v2}, LfC;->Z(I)V

    sget-object v2, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    invoke-static {v5, v14}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveAssets(LXB;I)Ljava/util/Map;

    move-result-object v7

    invoke-virtual {v2, v0, v7, v5, v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v7

    move-object v8, v9

    check-cast v8, Lcom/adapty/ui/internal/text/StringWrapper$Single;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v2

    if-eqz v2, :cond_3

    :goto_1
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_2

    :cond_3
    invoke-virtual {v7}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v2

    if-eqz v2, :cond_4

    goto :goto_1

    :cond_4
    const/high16 v2, 0x41700000    # 15.0f

    :goto_2
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_5

    invoke-static/range {p8 .. p8}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v6

    invoke-virtual {v5, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v6, LV31;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object v13

    sget-object v3, LTC;->h:LD02;

    invoke-virtual {v5, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LcR;

    invoke-interface {v3}, LcR;->d0()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    move-object/from16 v18, v7

    move-object/from16 v7, p3

    filled-new-array {v15, v14, v7, v13, v3}, [Ljava/lang/Object;

    move-result-object v3

    move-object/from16 p6, v3

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_3
    const/4 v3, 0x5

    if-ge v13, v3, :cond_6

    aget-object v3, p6, v13

    invoke-virtual {v5, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v14, v3

    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_6
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v14, :cond_7

    if-ne v3, v4, :cond_8

    :cond_7
    move-object/from16 v3, p8

    invoke-interface {v6, v3}, LV31;->setValue(Ljava/lang/Object;)V

    new-instance v3, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$1$1;

    invoke-direct {v3, v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$1$1;-><init>(LV31;)V

    invoke-static {v1, v2, v15, v3}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->access$createAutoSize(Lcom/adapty/ui/internal/ui/element/BaseTextElement;FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object v3

    invoke-virtual {v5, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    invoke-interface {v6}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, Lcom/adapty/ui/internal/ui/OverflowResult;

    if-eqz v13, :cond_9

    if-eqz v3, :cond_9

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getMinFontSize-XSAIIZE()J

    move-result-wide v19

    invoke-static/range {v19 .. v20}, LM92;->c(J)F

    move-result v4

    move v14, v4

    goto :goto_4

    :cond_9
    move v14, v2

    :goto_4
    if-eqz v13, :cond_a

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/OverflowResult;->getHeightOverflow()Z

    move-result v4

    const/4 v6, 0x1

    if-ne v4, v6, :cond_a

    sget-object v4, LrO0;->d:LrO0;

    sget v6, LoO0;->b:F

    invoke-static {v4}, LrO0;->a(LrO0;)LrO0;

    move-result-object v4

    move-object/from16 v33, v4

    goto :goto_5

    :cond_a
    const/16 v33, 0x0

    :goto_5
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLineHeight()Ljava/lang/Float;

    move-result-object v4

    if-eqz v4, :cond_b

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    move/from16 p6, v2

    move-object v6, v3

    const-wide v1, 0x100000000L

    invoke-static {v4, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v3

    new-instance v1, LM92;

    invoke-direct {v1, v3, v4}, LM92;-><init>(J)V

    goto :goto_6

    :cond_b
    move/from16 p6, v2

    move-object v6, v3

    const/4 v1, 0x0

    :goto_6
    const v2, -0x2986ca87

    invoke-virtual {v5, v2}, LfC;->Z(I)V

    if-nez v1, :cond_c

    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v4

    shr-int/lit8 v1, p9, 0xc

    and-int/lit16 v1, v1, 0x1c00

    or-int/lit16 v1, v1, 0x208

    move/from16 v3, p6

    move-object v2, v6

    move v6, v1

    move-object/from16 v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->defaultLineHeight-fYojcZw(LW62;FLandroid/graphics/Typeface;LXB;I)J

    move-result-wide v3

    move-object/from16 v17, v2

    :goto_7
    move-wide/from16 v31, v3

    const/4 v1, 0x0

    goto :goto_8

    :cond_c
    move-object/from16 v17, v6

    iget-wide v3, v1, LM92;->a:J

    goto :goto_7

    :goto_8
    invoke-virtual {v5, v1}, LfC;->p(Z)V

    sget-object v1, LV82;->a:LYC;

    invoke-virtual {v5, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v19, v1

    check-cast v19, LF92;

    new-instance v34, LVo1;

    invoke-direct/range {v34 .. v34}, LVo1;-><init>()V

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v1

    if-eqz v1, :cond_d

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v1

    if-eqz v1, :cond_d

    :goto_9
    iget-wide v1, v1, Lzz;->a:J

    :goto_a
    move-wide/from16 v20, v1

    goto :goto_b

    :cond_d
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v1

    if-eqz v1, :cond_e

    goto :goto_9

    :cond_e
    sget-wide v1, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->DEFAULT_TEXT_COLOR:J

    goto :goto_a

    :goto_b
    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v1

    if-eqz v1, :cond_10

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v1

    if-nez v1, :cond_f

    goto :goto_d

    :cond_f
    :goto_c
    move-object/from16 v24, v1

    const-wide v1, 0x100000000L

    goto :goto_e

    :cond_10
    :goto_d
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v1

    goto :goto_c

    :goto_e
    invoke-static {v14, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v22

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v1

    if-eqz v1, :cond_12

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v1

    if-nez v1, :cond_11

    goto :goto_10

    :cond_11
    :goto_f
    move-object/from16 v29, v1

    goto :goto_11

    :cond_12
    :goto_10
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v1

    goto :goto_f

    :goto_11
    invoke-static/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/TextAlignKt;->toComposeTextAlign(Lcom/adapty/ui/internal/ui/attributes/TextAlign;)I

    move-result v30

    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLetterSpacing()Ljava/lang/Float;

    move-result-object v1

    if-eqz v1, :cond_13

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    const-wide v2, 0x100000000L

    invoke-static {v1, v2, v3}, LyB2;->Q(FJ)J

    move-result-wide v1

    :goto_12
    move-wide/from16 v25, v1

    goto :goto_13

    :cond_13
    sget-wide v1, LM92;->c:J

    goto :goto_12

    :goto_13
    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v1

    if-eqz v1, :cond_14

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getBackgroundColor-QN2ZGVo()Lzz;

    move-result-object v1

    if-eqz v1, :cond_14

    :goto_14
    iget-wide v1, v1, Lzz;->a:J

    :goto_15
    move-wide/from16 v27, v1

    goto :goto_16

    :cond_14
    invoke-virtual/range {v18 .. v18}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getBackgroundColor-QN2ZGVo()Lzz;

    move-result-object v1

    if-eqz v1, :cond_15

    goto :goto_14

    :cond_15
    sget-wide v1, Lzz;->g:J

    goto :goto_15

    :goto_16
    const v35, 0xb5675c

    invoke-static/range {v19 .. v35}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v14

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object v2

    if-nez v15, :cond_16

    const/4 v4, 0x1

    goto :goto_17

    :cond_16
    const/4 v4, 0x0

    :goto_17
    shr-int/lit8 v1, p9, 0x3

    and-int/lit8 v1, v1, 0x70

    shr-int/lit8 v3, p9, 0xc

    and-int/lit16 v3, v3, 0x1c00

    or-int v6, v1, v3

    move-object/from16 v1, p0

    move-object v3, v7

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->rememberHeightFitController(Ljava/lang/Object;Ljava/lang/Integer;ZLXB;I)Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    move-result-object v2

    if-eqz v2, :cond_18

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getModifier()Lh11;

    move-result-object v1

    if-nez v1, :cond_17

    goto :goto_18

    :cond_17
    move-object v12, v1

    :cond_18
    :goto_18
    invoke-interface {v10, v12}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getActions()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1d

    if-eqz v11, :cond_1d

    const v3, -0x2986c5ad

    invoke-virtual {v5, v3}, LfC;->Z(I)V

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getActions()Ljava/util/List;

    move-result-object v3

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v4

    invoke-virtual {v5, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/NavigationEntry;

    new-instance v6, Lud;

    invoke-direct {v6}, Lud;-><init>()V

    new-instance v7, LJO0;

    new-instance v8, Ll92;

    iget-object v12, v14, LF92;->a:LPX1;

    move-object/from16 p6, v1

    const/4 v1, 0x0

    invoke-direct {v8, v12, v1, v1, v1}, Ll92;-><init>(LPX1;LPX1;LPX1;LPX1;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;

    invoke-direct {v1, v11, v3, v4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    const-string v3, "action"

    invoke-direct {v7, v3, v8, v1}, LJO0;-><init>(Ljava/lang/String;Ll92;LMO0;)V

    invoke-virtual {v6, v7}, Lud;->d(LJO0;)I

    move-result v1

    :try_start_0
    check-cast v9, Lcom/adapty/ui/internal/text/StringWrapper$Single;

    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v6, Lud;->a:Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v6, v1}, Lud;->c(I)V

    invoke-virtual {v6}, Lud;->e()Lwd;

    move-result-object v1

    if-eqz v2, :cond_19

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object v3

    if-eqz v3, :cond_19

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    :goto_19
    move v7, v3

    goto :goto_1a

    :cond_19
    if-eqz p3, :cond_1a

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_19

    :cond_1a
    const v7, 0x7fffffff

    :goto_1a
    if-eqz v2, :cond_1b

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getOnTextLayout()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    move-object v4, v2

    goto :goto_1b

    :cond_1b
    const/4 v4, 0x0

    :goto_1b
    if-eqz v13, :cond_1c

    const/4 v10, 0x0

    goto :goto_1c

    :cond_1c
    move-object/from16 v10, v17

    :goto_1c
    const/16 v12, 0x6000

    const/16 v13, 0x3a0

    move-object v2, v11

    move-object v11, v5

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v15, v2

    move-object v3, v14

    move-object/from16 v14, p0

    move-object/from16 v2, p6

    invoke-static/range {v1 .. v13}, LUv2;->b(Lwd;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;LW62;LXB;II)V

    move-object v5, v11

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LfC;->p(Z)V

    goto/16 :goto_21

    :catchall_0
    move-exception v0

    move-object/from16 v14, p0

    invoke-virtual {v6, v1}, Lud;->c(I)V

    throw v0

    :cond_1d
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object v15, v11

    move-object v3, v14

    move-object/from16 v14, p0

    const v4, -0x2986c124

    invoke-virtual {v5, v4}, LfC;->Z(I)V

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object v4

    if-eqz v1, :cond_1e

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object v6

    if-eqz v6, :cond_1e

    invoke-interface {v6}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    :goto_1d
    move v7, v6

    goto :goto_1e

    :cond_1e
    if-eqz p3, :cond_1f

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v6

    goto :goto_1d

    :cond_1f
    const v7, 0x7fffffff

    :goto_1e
    if-eqz v1, :cond_20

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getOnTextLayout()Lkotlin/jvm/functions/Function1;

    move-result-object v1

    move-object/from16 v36, v4

    move-object v4, v1

    move-object/from16 v1, v36

    goto :goto_1f

    :cond_20
    move-object v1, v4

    const/4 v4, 0x0

    :goto_1f
    if-eqz v13, :cond_21

    const/4 v9, 0x0

    goto :goto_20

    :cond_21
    move-object/from16 v9, v17

    :goto_20
    const v11, 0x40006000

    const/16 v12, 0x1a0

    move-object v10, v5

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v8, 0x0

    invoke-static/range {v1 .. v12}, LUv2;->c(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;LXB;II)V

    move-object v5, v10

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LfC;->p(Z)V

    :goto_21
    invoke-virtual {v5, v1}, LfC;->p(Z)V

    move-object/from16 v14, p5

    goto/16 :goto_36

    :cond_22
    move-object v14, v1

    move-object v15, v11

    instance-of v1, v9, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;

    if-eqz v1, :cond_39

    const v1, -0x2986bef5

    invoke-virtual {v5, v1}, LfC;->Z(I)V

    check-cast v9, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;

    invoke-direct {v14, v9}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->signature(Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;)I

    move-result v7

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v1

    invoke-virtual {v5, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v5, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_23

    if-ne v3, v4, :cond_24

    :cond_23
    invoke-virtual {v9, v15, v1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->resolve(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/text/AnnotatedStr;

    move-result-object v3

    invoke-virtual {v5, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    move-object v8, v3

    check-cast v8, Lcom/adapty/ui/internal/text/AnnotatedStr;

    sget-object v1, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    const/4 v2, 0x0

    invoke-static {v5, v2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveAssets(LXB;I)Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v1, v0, v3, v5, v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v9

    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v1

    if-eqz v1, :cond_25

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    move v3, v1

    goto :goto_22

    :cond_25
    const/high16 v3, 0x41700000    # 15.0f

    :goto_22
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_26

    const/4 v2, 0x0

    invoke-static {v2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-virtual {v5, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_26
    check-cast v1, LV31;

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    sget-object v10, LTC;->h:LD02;

    invoke-virtual {v5, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LcR;

    invoke-interface {v10}, LcR;->d0()F

    move-result v10

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    move-object/from16 v11, p3

    move-object/from16 v13, p4

    filled-new-array {v13, v2, v11, v6, v10}, [Ljava/lang/Object;

    move-result-object v2

    const/4 v6, 0x0

    const/4 v10, 0x0

    :goto_23
    const/4 v0, 0x5

    if-ge v6, v0, :cond_27

    aget-object v0, v2, v6

    invoke-virtual {v5, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v10, v0

    add-int/lit8 v6, v6, 0x1

    goto :goto_23

    :cond_27
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v10, :cond_28

    if-ne v0, v4, :cond_29

    :cond_28
    const/4 v0, 0x0

    goto :goto_24

    :cond_29
    move-object v2, v0

    const/4 v0, 0x0

    goto :goto_25

    :goto_24
    invoke-interface {v1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    new-instance v2, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$2$1;

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$2$1;-><init>(LV31;)V

    invoke-static {v14, v3, v13, v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->access$createAutoSize(Lcom/adapty/ui/internal/ui/element/BaseTextElement;FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object v2

    invoke-virtual {v5, v2}, LfC;->j0(Ljava/lang/Object;)V

    :goto_25
    check-cast v2, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Lcom/adapty/ui/internal/ui/OverflowResult;

    if-eqz v10, :cond_2a

    if-eqz v2, :cond_2a

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getMinFontSize-XSAIIZE()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, LM92;->c(J)F

    move-result v1

    goto :goto_26

    :cond_2a
    move v1, v3

    :goto_26
    if-eqz v10, :cond_2b

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/OverflowResult;->getHeightOverflow()Z

    move-result v4

    const/4 v6, 0x1

    if-ne v4, v6, :cond_2c

    sget-object v4, LrO0;->d:LrO0;

    sget v16, LoO0;->b:F

    invoke-static {v4}, LrO0;->a(LrO0;)LrO0;

    move-result-object v4

    move-object/from16 v30, v4

    goto :goto_27

    :cond_2b
    const/4 v6, 0x1

    :cond_2c
    move-object/from16 v30, v0

    :goto_27
    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLineHeight()Ljava/lang/Float;

    move-result-object v4

    if-eqz v4, :cond_2d

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    move/from16 p6, v1

    move/from16 v16, v7

    const-wide v0, 0x100000000L

    invoke-static {v4, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide v6

    new-instance v0, LM92;

    invoke-direct {v0, v6, v7}, LM92;-><init>(J)V

    goto :goto_28

    :cond_2d
    move/from16 p6, v1

    move/from16 v16, v7

    const/4 v0, 0x0

    :goto_28
    const v1, -0x2986ba03

    invoke-virtual {v5, v1}, LfC;->Z(I)V

    if-nez v0, :cond_2e

    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v4

    shr-int/lit8 v0, p9, 0xc

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v6, v0, 0x208

    move/from16 v7, p6

    move-object v1, v14

    const/16 v17, 0x1

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->defaultLineHeight-fYojcZw(LW62;FLandroid/graphics/Typeface;LXB;I)J

    move-result-wide v3

    move-object v14, v2

    :goto_29
    move-wide/from16 v28, v3

    const/4 v1, 0x0

    goto :goto_2a

    :cond_2e
    move/from16 v7, p6

    move-object v14, v2

    const/16 v17, 0x1

    iget-wide v3, v0, LM92;->a:J

    goto :goto_29

    :goto_2a
    invoke-virtual {v5, v1}, LfC;->p(Z)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-nez v13, :cond_2f

    move/from16 v4, v17

    goto :goto_2b

    :cond_2f
    const/4 v4, 0x0

    :goto_2b
    shr-int/lit8 v0, p9, 0x3

    and-int/lit8 v0, v0, 0x70

    shr-int/lit8 v1, p9, 0xc

    and-int/lit16 v1, v1, 0x1c00

    or-int v6, v0, v1

    move-object/from16 v1, p0

    move-object v3, v11

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->rememberHeightFitController(Ljava/lang/Object;Ljava/lang/Integer;ZLXB;I)Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    move-result-object v0

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/AnnotatedStr;->getValue()Lwd;

    move-result-object v1

    invoke-virtual {v8}, Lcom/adapty/ui/internal/text/AnnotatedStr;->getInlineContent()Ljava/util/Map;

    move-result-object v2

    if-eqz v0, :cond_30

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object v3

    if-eqz v3, :cond_30

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    goto :goto_2c

    :cond_30
    if-eqz p3, :cond_31

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_2c

    :cond_31
    const v3, 0x7fffffff

    :goto_2c
    if-eqz v0, :cond_32

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getOnTextLayout()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    goto :goto_2d

    :cond_32
    const/4 v4, 0x0

    :goto_2d
    sget-object v6, LV82;->a:LYC;

    invoke-virtual {v5, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v16, v6

    check-cast v16, LF92;

    new-instance v31, LVo1;

    invoke-direct/range {v31 .. v31}, LVo1;-><init>()V

    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v6

    move-object/from16 p6, v0

    move-object v8, v1

    if-eqz v6, :cond_33

    iget-wide v0, v6, Lzz;->a:J

    :goto_2e
    move-wide/from16 v17, v0

    goto :goto_2f

    :cond_33
    sget-wide v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->DEFAULT_TEXT_COLOR:J

    goto :goto_2e

    :goto_2f
    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v21

    const-wide v0, 0x100000000L

    invoke-static {v7, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide v19

    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v26

    invoke-static/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/TextAlignKt;->toComposeTextAlign(Lcom/adapty/ui/internal/ui/attributes/TextAlign;)I

    move-result v27

    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLetterSpacing()Ljava/lang/Float;

    move-result-object v6

    if-eqz v6, :cond_34

    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    invoke-static {v6, v0, v1}, LyB2;->Q(FJ)J

    move-result-wide v0

    :goto_30
    move-wide/from16 v22, v0

    goto :goto_31

    :cond_34
    sget-wide v0, LM92;->c:J

    goto :goto_30

    :goto_31
    invoke-virtual {v9}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getBackgroundColor-QN2ZGVo()Lzz;

    move-result-object v0

    if-eqz v0, :cond_35

    iget-wide v0, v0, Lzz;->a:J

    :goto_32
    move-wide/from16 v24, v0

    goto :goto_33

    :cond_35
    sget-wide v0, Lzz;->g:J

    goto :goto_32

    :goto_33
    const v32, 0xb5675c

    invoke-static/range {v16 .. v32}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v0

    if-eqz v10, :cond_36

    const/4 v10, 0x0

    goto :goto_34

    :cond_36
    move-object v10, v14

    :goto_34
    if-eqz p6, :cond_38

    invoke-virtual/range {p6 .. p6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getModifier()Lh11;

    move-result-object v1

    if-nez v1, :cond_37

    goto :goto_35

    :cond_37
    move-object v12, v1

    :cond_38
    :goto_35
    move-object/from16 v14, p5

    invoke-interface {v14, v12}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    const v12, 0x8006000

    const/16 v13, 0x2a0

    move-object v11, v5

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-object v9, v2

    move-object v2, v1

    move-object v1, v8

    const/4 v8, 0x0

    move v7, v3

    move-object v3, v0

    invoke-static/range {v1 .. v13}, LUv2;->b(Lwd;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;LW62;LXB;II)V

    move-object v5, v11

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LfC;->p(Z)V

    goto :goto_36

    :cond_39
    move-object/from16 v14, p5

    const/4 v1, 0x0

    const v0, -0x2986b3f9

    invoke-virtual {v5, v0}, LfC;->Z(I)V

    invoke-virtual {v5, v1}, LfC;->p(Z)V

    :goto_36
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v11

    if-nez v11, :cond_3a

    :goto_37
    return-void

    :cond_3a
    new-instance v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$2;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v8, p7

    move/from16 v9, p9

    move/from16 v10, p10

    move-object v6, v14

    move-object v7, v15

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$2;-><init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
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
