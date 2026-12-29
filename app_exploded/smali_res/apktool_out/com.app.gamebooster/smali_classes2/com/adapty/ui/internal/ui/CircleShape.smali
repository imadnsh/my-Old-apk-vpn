.class public final Lcom/adapty/ui/internal/ui/CircleShape;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAS1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/CircleShape;",
        "LAS1;",
        "<init>",
        "()V",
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
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/CircleShape;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/CircleShape;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/CircleShape;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/CircleShape;->INSTANCE:Lcom/adapty/ui/internal/ui/CircleShape;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;
    .locals 7

    const-string v0, "layoutDirection"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "density"

    invoke-static {p4, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p3, 0x20

    shr-long v0, p1, p3

    long-to-int p4, v0

    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    const-wide v1, 0xffffffffL

    and-long/2addr p1, v1

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p2, v0

    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    div-float/2addr p4, v0

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    div-float/2addr p1, v0

    invoke-static {p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p4

    int-to-long v3, p4

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v5, p1

    shl-long/2addr v3, p3

    and-long/2addr v5, v1

    or-long/2addr v3, v5

    invoke-static {}, Lka;->a()Lia;

    move-result-object p1

    shr-long p3, v3, p3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    sub-float/2addr p4, p2

    and-long v0, v3, v1

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    sub-float/2addr v1, p2

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    add-float/2addr p3, p2

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    add-float/2addr v0, p2

    sget-object p2, Ljm1;->a:Ljm1;

    iget-object v2, p1, Lia;->b:Landroid/graphics/RectF;

    if-nez v2, :cond_0

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p1, Lia;->b:Landroid/graphics/RectF;

    :cond_0
    iget-object v2, p1, Lia;->b:Landroid/graphics/RectF;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, p4, v1, p3, v0}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p3, p1, Lia;->a:Landroid/graphics/Path;

    iget-object p4, p1, Lia;->b:Landroid/graphics/RectF;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p2}, Lka;->b(Ljm1;)Landroid/graphics/Path$Direction;

    move-result-object p2

    invoke-virtual {p3, p4, p2}, Landroid/graphics/Path;->addOval(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    new-instance p2, Lsh1;

    invoke-direct {p2, p1}, Lsh1;-><init>(Lkm1;)V

    return-object p2
.end method
