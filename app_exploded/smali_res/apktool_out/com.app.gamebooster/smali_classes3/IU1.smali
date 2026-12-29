.class public final LIU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# instance fields
.field public final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LIU1;->a:F

    return-void
.end method


# virtual methods
.method public final getInterpolation(F)F
    .locals 10

    const/4 v0, 0x1

    int-to-double v0, v0

    const/16 v2, -0xa

    int-to-float v2, v2

    mul-float/2addr v2, p1

    float-to-double v2, v2

    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    const/4 v4, 0x4

    int-to-float v4, v4

    iget v5, p0, LIU1;->a:F

    div-float v4, v5, v4

    sub-float/2addr p1, v4

    float-to-double v6, p1

    const-wide v8, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v6, v8

    const/4 p1, 0x2

    int-to-double v8, p1

    mul-double/2addr v6, v8

    float-to-double v4, v5

    div-double/2addr v6, v4

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v4

    mul-double/2addr v4, v2

    add-double/2addr v4, v0

    double-to-float p1, v4

    return p1
.end method
