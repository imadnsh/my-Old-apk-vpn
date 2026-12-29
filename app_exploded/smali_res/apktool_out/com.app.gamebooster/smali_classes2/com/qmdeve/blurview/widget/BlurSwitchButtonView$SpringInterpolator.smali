.class Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SpringInterpolator"
.end annotation


# instance fields
.field private final factor:F

.field private final overshoot:F


# direct methods
.method public constructor <init>(FF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;->factor:F

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;->overshoot:F

    return-void
.end method


# virtual methods
.method public getInterpolation(F)F
    .locals 7

    const/high16 v0, -0x3ee00000    # -10.0f

    mul-float/2addr v0, p1

    float-to-double v0, v0

    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    neg-double v0, v0

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;->factor:F

    const/high16 v3, 0x40800000    # 4.0f

    div-float v3, v2, v3

    sub-float v3, p1, v3

    float-to-double v3, v3

    const-wide v5, 0x401921fb54442d18L    # 6.283185307179586

    mul-double/2addr v3, v5

    float-to-double v5, v2

    div-double/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v2

    mul-double/2addr v2, v0

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    add-double/2addr v2, v0

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;->overshoot:F

    const/high16 v1, 0x3f000000    # 0.5f

    invoke-static {p1, v1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    mul-float/2addr p1, v0

    float-to-double v0, p1

    add-double/2addr v2, v0

    double-to-float p1, v2

    return p1
.end method
