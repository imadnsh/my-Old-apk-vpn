.class public final LtA1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final synthetic a()J
    .locals 2

    sget-object v0, Lcom/facebook/react/views/modal/ReactModalHostView;->k:LtA1;

    invoke-direct {v0}, LtA1;->getScreenDisplayMetricsWithoutInsets()J

    move-result-wide v0

    return-wide v0
.end method

.method private final getScreenDisplayMetricsWithoutInsets()J
    .locals 5
    .annotation build LlV;
    .end annotation

    invoke-static {}, LZI;->z()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v2, Lcom/facebook/react/views/modal/ReactModalHostView;->l:I

    sub-int/2addr v0, v2

    int-to-float v0, v0

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    const/16 v3, 0x20

    shl-long/2addr v1, v3

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    or-long v0, v1, v3

    return-wide v0
.end method
