.class public final Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW62;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u0002*\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001a\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR \u0010\u0004\u001a\u00020\u00028\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001c\u001a\u0004\u0008\u001f\u0010\u001eR\u001d\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001cR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u0082\u0002\u000f\n\u0002\u0008\u0019\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006#"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;",
        "LW62;",
        "LM92;",
        "minFontSize",
        "maxFontSize",
        "stepSize",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/ui/OverflowResult;",
        "LTi2;",
        "onOverflowAtMin",
        "<init>",
        "(JJJLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "LX62;",
        "LqE;",
        "constraints",
        "Lwd;",
        "text",
        "getFontSize-Ci0_558",
        "(LX62;JLwd;)J",
        "getFontSize",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "J",
        "getMinFontSize-XSAIIZE",
        "()J",
        "getMaxFontSize-XSAIIZE",
        "Lkotlin/jvm/functions/Function1;",
        "lastChosenK",
        "Ljava/lang/Integer;",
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
.field private lastChosenK:Ljava/lang/Integer;

.field private final maxFontSize:J

.field private final minFontSize:J

.field private final onOverflowAtMin:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final stepSize:J


# direct methods
.method private constructor <init>(JJJLkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJ",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    .line 4
    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->maxFontSize:J

    .line 5
    iput-wide p5, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->stepSize:J

    .line 6
    iput-object p7, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->onOverflowAtMin:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(JJJLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;-><init>(JJJLkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final getFontSize_Ci0_558$checkOverflowAt(LX62;JLwd;JF)Lcom/adapty/ui/internal/ui/OverflowResult;
    .locals 20

    move-object/from16 v0, p0

    move/from16 v1, p6

    invoke-interface {v0, v1}, LcR;->u(F)J

    move-result-wide v1

    check-cast v0, LU21;

    iget-object v3, v0, LU21;->b:LV21;

    iget-object v4, v3, LV21;->l:LF92;

    invoke-static {v1, v2}, LM92;->d(J)Z

    move-result v5

    if-eqz v5, :cond_0

    iget-object v5, v3, LV21;->l:LF92;

    iget-object v5, v5, LF92;->a:LPX1;

    iget-wide v5, v5, LPX1;->b:J

    invoke-static {v5, v6, v1, v2}, LW21;->a(JJ)J

    move-result-wide v1

    :cond_0
    move-wide v8, v1

    iget-object v1, v3, LV21;->l:LF92;

    iget-object v1, v1, LF92;->a:LPX1;

    iget-wide v1, v1, LPX1;->b:J

    invoke-static {v8, v9, v1, v2}, LM92;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v5, v3, LV21;->l:LF92;

    const/16 v18, 0x0

    const v19, 0xfffffd

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    invoke-static/range {v5 .. v19}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v1

    invoke-virtual {v3, v1}, LV21;->f(LF92;)V

    :cond_1
    iget v1, v3, LV21;->f:I

    const/4 v2, 0x1

    if-le v1, v2, :cond_2

    iget-object v1, v3, LV21;->n:LbJ0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    move-wide/from16 v5, p1

    invoke-virtual {v3, v5, v6, v1}, LV21;->h(JLbJ0;)J

    move-result-wide v5

    goto :goto_0

    :cond_2
    move-wide/from16 v5, p1

    :goto_0
    iget-object v1, v3, LV21;->n:LbJ0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3, v5, v6, v1}, LV21;->b(JLbJ0;)LS21;

    move-result-object v1

    iget-object v7, v3, LV21;->n:LbJ0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3, v7, v5, v6, v1}, LV21;->g(LbJ0;JLS21;)Le92;

    move-result-object v1

    iget-object v5, v1, Le92;->b:LS21;

    iget-object v6, v1, Le92;->a:LZ82;

    iget-wide v7, v1, Le92;->c:J

    iput-object v1, v0, LU21;->a:Le92;

    invoke-virtual {v3, v4}, LV21;->f(LF92;)V

    invoke-static/range {p4 .. p5}, LqE;->d(J)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    const/16 v0, 0x20

    shr-long v9, v7, v0

    long-to-int v0, v9

    invoke-static/range {p4 .. p5}, LqE;->h(J)I

    move-result v4

    if-le v0, v4, :cond_3

    move v0, v2

    goto :goto_1

    :cond_3
    move v0, v3

    :goto_1
    invoke-static/range {p4 .. p5}, LqE;->c(J)Z

    move-result v4

    if-eqz v4, :cond_4

    const-wide v9, 0xffffffffL

    and-long/2addr v7, v9

    long-to-int v4, v7

    invoke-static/range {p4 .. p5}, LqE;->g(J)I

    move-result v7

    if-le v4, v7, :cond_4

    move v4, v2

    goto :goto_2

    :cond_4
    move v4, v3

    :goto_2
    iget v7, v6, LZ82;->f:I

    if-ne v7, v2, :cond_5

    goto :goto_3

    :cond_5
    const/4 v8, 0x3

    if-ne v7, v8, :cond_6

    :goto_3
    invoke-virtual {v1}, Le92;->d()Z

    move-result v2

    goto :goto_6

    :cond_6
    const/4 v8, 0x4

    if-ne v7, v8, :cond_7

    goto :goto_4

    :cond_7
    const/4 v8, 0x5

    if-ne v7, v8, :cond_8

    goto :goto_4

    :cond_8
    const/4 v8, 0x2

    if-ne v7, v8, :cond_c

    :goto_4
    iget v6, v5, LS21;->f:I

    move v7, v3

    :goto_5
    if-ge v7, v6, :cond_a

    invoke-virtual {v5, v7}, LS21;->m(I)V

    iget-object v8, v5, LS21;->h:Ljava/util/ArrayList;

    invoke-static {v7, v8}, Lqh2;->M(ILjava/util/List;)I

    move-result v9

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lml1;

    iget-object v8, v8, Lml1;->a:Lda;

    iget-object v8, v8, Lda;->d:LY82;

    iget-object v8, v8, LY82;->f:Landroid/text/Layout;

    sget-object v9, Lg92;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v8, v7}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v8

    if-lez v8, :cond_9

    goto :goto_6

    :cond_9
    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :cond_a
    invoke-virtual {v1}, Le92;->d()Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_6

    :cond_b
    move v2, v3

    :goto_6
    new-instance v1, Lcom/adapty/ui/internal/ui/OverflowResult;

    invoke-direct {v1, v2, v0, v4}, Lcom/adapty/ui/internal/ui/OverflowResult;-><init>(ZZZ)V

    return-object v1

    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    iget v1, v6, LZ82;->f:I

    invoke-static {v1}, Lqh2;->s0(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "TextOverflow "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " is not supported."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static final getFontSize_Ci0_558$pxForK(FFI)F
    .locals 0

    int-to-float p2, p2

    mul-float/2addr p2, p1

    add-float/2addr p2, p0

    return p2
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p1, p0, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    iget-wide v3, p1, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    invoke-static {v3, v4, v5, v6}, LM92;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-wide v3, p1, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->maxFontSize:J

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->maxFontSize:J

    invoke-static {v3, v4, v5, v6}, LM92;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-wide v3, p1, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->stepSize:J

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->stepSize:J

    invoke-static {v3, v4, v5, v6}, LM92;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public getFontSize-Ci0_558(LX62;JLwd;)J
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v8, 0x0

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const-string v2, "$this$getFontSize"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "text"

    move-object/from16 v4, p4

    invoke-static {v4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v2, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->stepSize:J

    move-object v5, v1

    check-cast v5, LU21;

    invoke-virtual {v5, v2, v3}, LU21;->I(J)F

    move-result v10

    iget-wide v2, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    invoke-virtual {v5, v2, v3}, LU21;->I(J)F

    move-result v2

    iget-wide v6, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->maxFontSize:J

    invoke-virtual {v5, v6, v7}, LU21;->I(J)F

    move-result v3

    invoke-static {v10}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v5

    if-nez v5, :cond_a

    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_a

    const/4 v5, 0x0

    cmpg-float v6, v10, v5

    if-gtz v6, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-static {v5, v2}, Ljava/lang/Math;->max(FF)F

    move-result v11

    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    cmpg-float v3, v2, v11

    if-gtz v3, :cond_1

    iput-object v9, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->lastChosenK:Ljava/lang/Integer;

    invoke-interface {v1, v11}, LcR;->u(F)J

    move-result-wide v1

    return-wide v1

    :cond_1
    sub-float/2addr v2, v11

    div-float/2addr v2, v10

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    move-result-wide v2

    double-to-float v2, v2

    float-to-int v2, v2

    if-gez v2, :cond_2

    move v2, v8

    :cond_2
    const v17, 0x7fffffff

    const/16 v18, 0x7

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-wide/from16 v12, p2

    invoke-static/range {v12 .. v18}, LqE;->a(JIIIII)J

    move-result-wide v5

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->lastChosenK:Ljava/lang/Integer;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_3
    move v12, v2

    invoke-static {v11, v10, v8}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$pxForK(FFI)F

    move-result v7

    move-wide v2, v5

    move-wide/from16 v5, p2

    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$checkOverflowAt(LX62;JLwd;JF)Lcom/adapty/ui/internal/ui/OverflowResult;

    move-result-object v7

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/OverflowResult;->getDidOverflow()Z

    move-result v1

    if-eqz v1, :cond_5

    iput-object v9, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->lastChosenK:Ljava/lang/Integer;

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->onOverflowAtMin:Lkotlin/jvm/functions/Function1;

    if-eqz v1, :cond_4

    invoke-interface {v1, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget-wide v1, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    return-wide v1

    :cond_5
    invoke-static {v11, v10, v12}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$pxForK(FFI)F

    move-result v7

    move-object/from16 v1, p1

    move-wide/from16 v5, p2

    move-object/from16 v4, p4

    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$checkOverflowAt(LX62;JLwd;JF)Lcom/adapty/ui/internal/ui/OverflowResult;

    move-result-object v9

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/OverflowResult;->getDidOverflow()Z

    move-result v4

    if-nez v4, :cond_6

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->lastChosenK:Ljava/lang/Integer;

    invoke-interface {v1, v7}, LcR;->u(F)J

    move-result-wide v1

    return-wide v1

    :cond_6
    add-int/lit8 v12, v12, -0x1

    if-gez v12, :cond_7

    move v12, v8

    :cond_7
    move v9, v8

    :goto_0
    if-gt v8, v12, :cond_9

    add-int v4, v8, v12

    ushr-int/lit8 v13, v4, 0x1

    invoke-static {v11, v10, v13}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$pxForK(FFI)F

    move-result v7

    move-wide/from16 v5, p2

    move-object/from16 v4, p4

    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$checkOverflowAt(LX62;JLwd;JF)Lcom/adapty/ui/internal/ui/OverflowResult;

    move-result-object v7

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/OverflowResult;->getDidOverflow()Z

    move-result v4

    if-eqz v4, :cond_8

    add-int/lit8 v12, v13, -0x1

    goto :goto_0

    :cond_8
    add-int/lit8 v8, v13, 0x1

    move v9, v13

    goto :goto_0

    :cond_9
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->lastChosenK:Ljava/lang/Integer;

    invoke-static {v11, v10, v9}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getFontSize_Ci0_558$pxForK(FFI)F

    move-result v2

    invoke-interface {v1, v2}, LcR;->u(F)J

    move-result-wide v1

    return-wide v1

    :cond_a
    :goto_1
    invoke-interface {v1, v2}, LcR;->u(F)J

    move-result-wide v1

    return-wide v1
.end method

.method public final getMaxFontSize-XSAIIZE()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->maxFontSize:J

    return-wide v0
.end method

.method public final getMinFontSize-XSAIIZE()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->minFontSize:J

    sget-object v2, LM92;->b:[LN92;

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->maxFontSize:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->stepSize:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
