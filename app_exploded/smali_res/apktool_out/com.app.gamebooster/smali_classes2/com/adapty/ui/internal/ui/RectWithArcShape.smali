.class public final Lcom/adapty/ui/internal/ui/RectWithArcShape;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAS1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J-\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001a\u0010\u001e\u001a\u00020\u001d2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010#\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006$"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/RectWithArcShape;",
        "LAS1;",
        "",
        "arcHeight",
        "",
        "segments",
        "<init>",
        "(FI)V",
        "Lkm1;",
        "path",
        "LiE1;",
        "bounds",
        "startY",
        "peakY",
        "LTi2;",
        "addParabola",
        "(Lkm1;LiE1;FFI)V",
        "LoV1;",
        "size",
        "LbJ0;",
        "layoutDirection",
        "LcR;",
        "density",
        "Lvh1;",
        "createOutline-Pq9zytI",
        "(JLbJ0;LcR;)Lvh1;",
        "createOutline",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "F",
        "I",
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
.field private final arcHeight:F

.field private final segments:I


# direct methods
.method public constructor <init>(FI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    iput p2, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->segments:I

    return-void
.end method

.method public synthetic constructor <init>(FIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/16 p2, 0x32

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/ui/RectWithArcShape;-><init>(FI)V

    return-void
.end method

.method private final addParabola(Lkm1;LiE1;FFI)V
    .locals 8

    sub-float/2addr p3, p4

    const/4 v0, 0x4

    int-to-float v0, v0

    mul-float/2addr p3, v0

    iget v0, p2, LiE1;->c:F

    iget v1, p2, LiE1;->a:F

    sub-float/2addr v0, v1

    float-to-double v2, v0

    const/4 v0, 0x2

    int-to-double v4, v0

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    double-to-float v0, v2

    div-float/2addr p3, v0

    if-ltz p5, :cond_0

    const/4 v0, 0x0

    :goto_0
    iget v2, p2, LiE1;->c:F

    sub-float/2addr v2, v1

    int-to-float v3, v0

    mul-float/2addr v2, v3

    int-to-float v3, p5

    div-float/2addr v2, v3

    add-float/2addr v2, v1

    invoke-virtual {p2}, LiE1;->b()J

    move-result-wide v6

    const/16 v3, 0x20

    shr-long/2addr v6, v3

    long-to-int v3, v6

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    sub-float v3, v2, v3

    float-to-double v6, v3

    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v6

    double-to-float v3, v6

    mul-float/2addr v3, p3

    add-float/2addr v3, p4

    move-object v6, p1

    check-cast v6, Lia;

    invoke-virtual {v6, v2, v3}, Lia;->e(FF)V

    if-eq v0, p5, :cond_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;
    .locals 6

    const-string v0, "layoutDirection"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "density"

    invoke-static {p4, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lka;->a()Lia;

    move-result-object v1

    new-instance v2, LiE1;

    const/16 p3, 0x20

    shr-long p3, p1, p3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    const-wide v3, 0xffffffffL

    and-long/2addr p1, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    const/4 p2, 0x0

    const/4 v3, 0x0

    invoke-direct {v2, p2, v3, p3, p1}, LiE1;-><init>(FFFF)V

    iget-object p4, v1, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {p4, p2, p1}, Landroid/graphics/Path;->moveTo(FF)V

    iget v0, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    cmpl-float v4, v0, p2

    const/high16 v5, 0x40000000    # 2.0f

    if-lez v4, :cond_0

    add-float/2addr v0, v3

    invoke-virtual {v1, p2, v0}, Lia;->e(FF)V

    iget p2, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    div-float/2addr p2, v5

    add-float v4, p2, v3

    iget v5, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->segments:I

    move v3, v0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/RectWithArcShape;->addParabola(Lkm1;LiE1;FFI)V

    move-object v2, v1

    move-object v1, v0

    move-object v1, v2

    goto :goto_0

    :cond_0
    move v4, v0

    move-object v0, p0

    cmpg-float v4, v4, p2

    if-gez v4, :cond_1

    invoke-virtual {v1, p2, v3}, Lia;->e(FF)V

    iget p2, v0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    div-float/2addr p2, v5

    sub-float v4, v3, p2

    iget v5, v0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->segments:I

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/RectWithArcShape;->addParabola(Lkm1;LiE1;FFI)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1, p2, v3}, Lia;->e(FF)V

    invoke-virtual {v1, p3, v3}, Lia;->e(FF)V

    :goto_0
    invoke-virtual {v1, p3, p1}, Lia;->e(FF)V

    invoke-virtual {p4}, Landroid/graphics/Path;->close()V

    new-instance p1, Lsh1;

    invoke-direct {p1, v1}, Lsh1;-><init>(Lkm1;)V

    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const-class v2, Lcom/adapty/ui/internal/ui/RectWithArcShape;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type com.adapty.ui.internal.ui.RectWithArcShape"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/ui/internal/ui/RectWithArcShape;

    iget v1, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    iget v3, p1, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    cmpg-float v1, v1, v3

    if-nez v1, :cond_4

    iget v1, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->segments:I

    iget p1, p1, Lcom/adapty/ui/internal/ui/RectWithArcShape;->segments:I

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0

    :cond_4
    return v2
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->arcHeight:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/adapty/ui/internal/ui/RectWithArcShape;->segments:I

    add-int/2addr v0, v1

    return v0
.end method
