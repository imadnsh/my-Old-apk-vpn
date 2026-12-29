.class final Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAS1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ-\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0016\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;",
        "LAS1;",
        "",
        "progress",
        "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "align",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "cornerRadius",
        "<init>",
        "(FLcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V",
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
        "F",
        "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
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
.field private final align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

.field private final cornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

.field private final progress:F


# direct methods
.method public constructor <init>(FLcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V
    .locals 1

    const-string v0, "align"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;->progress:F

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;->align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;->cornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    return-void
.end method


# virtual methods
.method public createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;
    .locals 7

    const-string v0, "layoutDirection"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "density"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;->progress:F

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    invoke-static {v2, v4, v3}, Lfk0;->q(FFF)F

    move-result v2

    mul-float/2addr v2, v1

    sget-object v1, LbJ0;->b:LbJ0;

    const/4 v3, 0x1

    if-ne p3, v1, :cond_0

    move p3, v3

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;->align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    sget-object v5, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v5, v1

    if-eq v1, v3, :cond_5

    const/4 v3, 0x2

    if-eq v1, v3, :cond_5

    const/4 v3, 0x3

    if-eq v1, v3, :cond_3

    const/4 v3, 0x4

    if-eq v1, v3, :cond_3

    const/4 v3, 0x5

    if-eq v1, v3, :cond_2

    if-eqz p3, :cond_1

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    :goto_1
    sub-float/2addr p3, v2

    goto :goto_3

    :cond_1
    :goto_2
    move p3, v4

    goto :goto_3

    :cond_2
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    sub-float/2addr p3, v2

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p3, v0

    goto :goto_3

    :cond_3
    if-eqz p3, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    goto :goto_1

    :cond_5
    if-eqz p3, :cond_1

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    goto :goto_1

    :goto_3
    new-instance v0, LiE1;

    add-float/2addr v2, p3

    const-wide v5, 0xffffffffL

    and-long/2addr p1, v5

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-direct {v0, p3, v4, v2, p1}, LiE1;-><init>(FFFF)V

    new-instance p1, Lsh1;

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;->cornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    invoke-static {v0, p2, p4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElementKt;->access$buildProgressPath(LiE1;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;LcR;)Lkm1;

    move-result-object p2

    invoke-direct {p1, p2}, Lsh1;-><init>(Lkm1;)V

    return-object p1
.end method
