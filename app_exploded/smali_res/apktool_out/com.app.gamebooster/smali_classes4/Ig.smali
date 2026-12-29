.class public abstract LIg;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static A(ILjava/lang/String;)V
    .locals 2

    int-to-long v0, p0

    invoke-static {p1, v0, v1}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    return-void
.end method

.method public static B(Landroid/view/ViewGroup;Z)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->suppressLayout(Z)V

    return-void
.end method

.method public static a(Ljava/lang/String;I)V
    .locals 0

    invoke-static {p0, p1}, Landroid/os/Trace;->beginAsyncSection(Ljava/lang/String;I)V

    return-void
.end method

.method public static b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 1

    if-nez p1, :cond_0

    new-instance p1, Landroid/graphics/ColorMatrixColorFilter;

    invoke-direct {p1, p0}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    invoke-static {p1}, LRE;->i(Landroid/graphics/ColorMatrixColorFilter;)Landroid/graphics/RenderEffect;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0

    :cond_0
    new-instance v0, Landroid/graphics/ColorMatrixColorFilter;

    invoke-direct {v0, p0}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    invoke-static {v0, p1}, LRE;->j(Landroid/graphics/ColorMatrixColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static c(F)Landroid/graphics/ColorMatrix;
    .locals 5

    const/16 v0, 0xff

    int-to-float v0, v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float v1, p0, v1

    neg-float v1, v1

    const/high16 v2, 0x3f000000    # 0.5f

    add-float/2addr v1, v2

    mul-float/2addr v1, v0

    new-instance v0, Landroid/graphics/ColorMatrix;

    const/16 v2, 0x14

    new-array v2, v2, [F

    const/4 v3, 0x0

    aput p0, v2, v3

    const/4 v3, 0x1

    const/4 v4, 0x0

    aput v4, v2, v3

    const/4 v3, 0x2

    aput v4, v2, v3

    const/4 v3, 0x3

    aput v4, v2, v3

    const/4 v3, 0x4

    aput v1, v2, v3

    const/4 v3, 0x5

    aput v4, v2, v3

    const/4 v3, 0x6

    aput p0, v2, v3

    const/4 v3, 0x7

    aput v4, v2, v3

    const/16 v3, 0x8

    aput v4, v2, v3

    const/16 v3, 0x9

    aput v1, v2, v3

    const/16 v3, 0xa

    aput v4, v2, v3

    const/16 v3, 0xb

    aput v4, v2, v3

    const/16 v3, 0xc

    aput p0, v2, v3

    const/16 p0, 0xd

    aput v4, v2, p0

    const/16 p0, 0xe

    aput v1, v2, p0

    const/16 p0, 0xf

    aput v4, v2, p0

    const/16 p0, 0x10

    aput v4, v2, p0

    const/16 p0, 0x11

    aput v4, v2, p0

    const/high16 p0, 0x3f800000    # 1.0f

    const/16 v1, 0x12

    aput p0, v2, v1

    const/16 p0, 0x13

    aput v4, v2, p0

    invoke-direct {v0, v2}, Landroid/graphics/ColorMatrix;-><init>([F)V

    return-object v0
.end method

.method public static d(F)Landroid/graphics/ColorMatrix;
    .locals 9

    const/4 v0, 0x1

    int-to-float v1, v0

    sub-float/2addr v1, p0

    new-instance p0, Landroid/graphics/ColorMatrix;

    const v2, 0x3f49930c    # 0.7874f

    mul-float/2addr v2, v1

    const v3, 0x3e59b3d0    # 0.2126f

    add-float/2addr v2, v3

    const v4, 0x3f371759    # 0.7152f

    mul-float v5, v1, v4

    sub-float v5, v4, v5

    const v6, 0x3d93dd98    # 0.0722f

    mul-float v7, v1, v6

    sub-float v7, v6, v7

    mul-float v8, v1, v3

    sub-float/2addr v3, v8

    const v8, 0x3e91d14e    # 0.2848f

    mul-float/2addr v8, v1

    add-float/2addr v8, v4

    const v4, 0x3f6d844d    # 0.9278f

    mul-float/2addr v1, v4

    add-float/2addr v1, v6

    const/16 v4, 0x14

    new-array v4, v4, [F

    const/4 v6, 0x0

    aput v2, v4, v6

    aput v5, v4, v0

    const/4 v0, 0x2

    aput v7, v4, v0

    const/4 v0, 0x3

    const/4 v2, 0x0

    aput v2, v4, v0

    const/4 v0, 0x4

    aput v2, v4, v0

    const/4 v0, 0x5

    aput v3, v4, v0

    const/4 v0, 0x6

    aput v8, v4, v0

    const/4 v0, 0x7

    aput v7, v4, v0

    const/16 v0, 0x8

    aput v2, v4, v0

    const/16 v0, 0x9

    aput v2, v4, v0

    const/16 v0, 0xa

    aput v3, v4, v0

    const/16 v0, 0xb

    aput v5, v4, v0

    const/16 v0, 0xc

    aput v1, v4, v0

    const/16 v0, 0xd

    aput v2, v4, v0

    const/16 v0, 0xe

    aput v2, v4, v0

    const/16 v0, 0xf

    aput v2, v4, v0

    const/16 v0, 0x10

    aput v2, v4, v0

    const/16 v0, 0x11

    aput v2, v4, v0

    const/high16 v0, 0x3f800000    # 1.0f

    const/16 v1, 0x12

    aput v0, v4, v1

    const/16 v0, 0x13

    aput v2, v4, v0

    invoke-direct {p0, v4}, Landroid/graphics/ColorMatrix;-><init>([F)V

    return-object p0
.end method

.method public static e(F)Landroid/graphics/ColorMatrix;
    .locals 15

    float-to-double v0, p0

    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v2

    double-to-float p0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float v0, v0

    new-instance v1, Landroid/graphics/ColorMatrix;

    const v2, 0x3f4978d5    # 0.787f

    mul-float v3, p0, v2

    const v4, 0x3e5a1cac    # 0.213f

    add-float/2addr v3, v4

    mul-float v5, v0, v4

    sub-float/2addr v3, v5

    const v5, 0x3f370a3d    # 0.715f

    mul-float v6, p0, v5

    sub-float v6, v5, v6

    mul-float v7, v0, v5

    sub-float v8, v6, v7

    const v9, 0x3d9374bc    # 0.072f

    mul-float v10, p0, v9

    sub-float v10, v9, v10

    const v11, 0x3f6d9168    # 0.928f

    mul-float v12, v0, v11

    add-float/2addr v12, v10

    mul-float v13, p0, v4

    sub-float/2addr v4, v13

    const v13, 0x3e126e98    # 0.143f

    mul-float/2addr v13, v0

    add-float/2addr v13, v4

    const v14, 0x3e91eb85    # 0.285f

    mul-float/2addr v14, p0

    add-float/2addr v14, v5

    const v5, 0x3e0f5c29    # 0.14f

    mul-float/2addr v5, v0

    add-float/2addr v5, v14

    const v14, 0x3e90e560    # 0.283f

    mul-float/2addr v14, v0

    sub-float/2addr v10, v14

    mul-float/2addr v2, v0

    sub-float/2addr v4, v2

    add-float/2addr v6, v7

    mul-float/2addr p0, v11

    add-float/2addr p0, v9

    mul-float/2addr v0, v9

    add-float/2addr v0, p0

    const/16 p0, 0x14

    new-array p0, p0, [F

    const/4 v2, 0x0

    aput v3, p0, v2

    const/4 v2, 0x1

    aput v8, p0, v2

    const/4 v2, 0x2

    aput v12, p0, v2

    const/4 v2, 0x3

    const/4 v3, 0x0

    aput v3, p0, v2

    const/4 v2, 0x4

    aput v3, p0, v2

    const/4 v2, 0x5

    aput v13, p0, v2

    const/4 v2, 0x6

    aput v5, p0, v2

    const/4 v2, 0x7

    aput v10, p0, v2

    const/16 v2, 0x8

    aput v3, p0, v2

    const/16 v2, 0x9

    aput v3, p0, v2

    const/16 v2, 0xa

    aput v4, p0, v2

    const/16 v2, 0xb

    aput v6, p0, v2

    const/16 v2, 0xc

    aput v0, p0, v2

    const/16 v0, 0xd

    aput v3, p0, v0

    const/16 v0, 0xe

    aput v3, p0, v0

    const/16 v0, 0xf

    aput v3, p0, v0

    const/16 v0, 0x10

    aput v3, p0, v0

    const/16 v0, 0x11

    aput v3, p0, v0

    const/high16 v0, 0x3f800000    # 1.0f

    const/16 v2, 0x12

    aput v0, p0, v2

    const/16 v0, 0x13

    aput v3, p0, v0

    invoke-direct {v1, p0}, Landroid/graphics/ColorMatrix;-><init>([F)V

    return-object v1
.end method

.method public static f(F)Landroid/graphics/ColorMatrix;
    .locals 6

    const/4 v0, 0x1

    int-to-float v1, v0

    const/4 v2, 0x2

    int-to-float v3, v2

    mul-float/2addr v3, p0

    sub-float/2addr v1, v3

    const/16 v3, 0xff

    int-to-float v3, v3

    mul-float/2addr p0, v3

    new-instance v3, Landroid/graphics/ColorMatrix;

    const/16 v4, 0x14

    new-array v4, v4, [F

    const/4 v5, 0x0

    aput v1, v4, v5

    const/4 v5, 0x0

    aput v5, v4, v0

    aput v5, v4, v2

    const/4 v0, 0x3

    aput v5, v4, v0

    const/4 v0, 0x4

    aput p0, v4, v0

    const/4 v0, 0x5

    aput v5, v4, v0

    const/4 v0, 0x6

    aput v1, v4, v0

    const/4 v0, 0x7

    aput v5, v4, v0

    const/16 v0, 0x8

    aput v5, v4, v0

    const/16 v0, 0x9

    aput p0, v4, v0

    const/16 v0, 0xa

    aput v5, v4, v0

    const/16 v0, 0xb

    aput v5, v4, v0

    const/16 v0, 0xc

    aput v1, v4, v0

    const/16 v0, 0xd

    aput v5, v4, v0

    const/16 v0, 0xe

    aput p0, v4, v0

    const/16 p0, 0xf

    aput v5, v4, p0

    const/16 p0, 0x10

    aput v5, v4, p0

    const/16 p0, 0x11

    aput v5, v4, p0

    const/high16 p0, 0x3f800000    # 1.0f

    const/16 v0, 0x12

    aput p0, v4, v0

    const/16 p0, 0x13

    aput v5, v4, p0

    invoke-direct {v3, v4}, Landroid/graphics/ColorMatrix;-><init>([F)V

    return-object v3
.end method

.method public static g(F)Landroid/graphics/ColorMatrix;
    .locals 12

    const/4 v0, 0x1

    int-to-float v1, v0

    sub-float/2addr v1, p0

    new-instance p0, Landroid/graphics/ColorMatrix;

    const v2, 0x3f1b645a    # 0.607f

    mul-float/2addr v2, v1

    const v3, 0x3ec9374c    # 0.393f

    add-float/2addr v2, v3

    const v3, 0x3f44dd2f    # 0.769f

    mul-float v4, v1, v3

    sub-float/2addr v3, v4

    const v4, 0x3e418937    # 0.189f

    mul-float v5, v1, v4

    sub-float/2addr v4, v5

    const v5, 0x3eb2b021    # 0.349f

    mul-float v6, v1, v5

    sub-float/2addr v5, v6

    const v6, 0x3ea0c49c    # 0.314f

    mul-float/2addr v6, v1

    const v7, 0x3f2f9db2    # 0.686f

    add-float/2addr v6, v7

    const v7, 0x3e2c0831    # 0.168f

    mul-float v8, v1, v7

    sub-float/2addr v7, v8

    const v8, 0x3e8b4396    # 0.272f

    mul-float v9, v1, v8

    sub-float/2addr v8, v9

    const v9, 0x3f08b439    # 0.534f

    mul-float v10, v1, v9

    sub-float/2addr v9, v10

    const v10, 0x3f5e76c9    # 0.869f

    mul-float/2addr v1, v10

    const v10, 0x3e0624dd    # 0.131f

    add-float/2addr v1, v10

    const/16 v10, 0x14

    new-array v10, v10, [F

    const/4 v11, 0x0

    aput v2, v10, v11

    aput v3, v10, v0

    const/4 v0, 0x2

    aput v4, v10, v0

    const/4 v0, 0x3

    const/4 v2, 0x0

    aput v2, v10, v0

    const/4 v0, 0x4

    aput v2, v10, v0

    const/4 v0, 0x5

    aput v5, v10, v0

    const/4 v0, 0x6

    aput v6, v10, v0

    const/4 v0, 0x7

    aput v7, v10, v0

    const/16 v0, 0x8

    aput v2, v10, v0

    const/16 v0, 0x9

    aput v2, v10, v0

    const/16 v0, 0xa

    aput v8, v10, v0

    const/16 v0, 0xb

    aput v9, v10, v0

    const/16 v0, 0xc

    aput v1, v10, v0

    const/16 v0, 0xd

    aput v2, v10, v0

    const/16 v0, 0xe

    aput v2, v10, v0

    const/16 v0, 0xf

    aput v2, v10, v0

    const/16 v0, 0x10

    aput v2, v10, v0

    const/16 v0, 0x11

    aput v2, v10, v0

    const/high16 v0, 0x3f800000    # 1.0f

    const/16 v1, 0x12

    aput v0, v10, v1

    const/16 v0, 0x13

    aput v2, v10, v0

    invoke-direct {p0, v10}, Landroid/graphics/ColorMatrix;-><init>([F)V

    return-object p0
.end method

.method public static h(Ljava/lang/String;I)V
    .locals 0

    invoke-static {p0, p1}, Landroid/os/Trace;->endAsyncSection(Ljava/lang/String;I)V

    return-void
.end method

.method public static i(Landroid/view/View;)Landroid/view/contentcapture/ContentCaptureSession;
    .locals 0

    invoke-virtual {p0}, Landroid/view/View;->getContentCaptureSession()Landroid/view/contentcapture/ContentCaptureSession;

    move-result-object p0

    return-object p0
.end method

.method public static j(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Landroid/content/Context;->getOpPackageName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static k()Z
    .locals 1

    invoke-static {}, Landroid/os/Trace;->isEnabled()Z

    move-result v0

    return v0
.end method

.method public static l(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;J)Landroid/view/autofill/AutofillId;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Landroid/view/contentcapture/ContentCaptureSession;->newAutofillId(Landroid/view/autofill/AutofillId;J)Landroid/view/autofill/AutofillId;

    move-result-object p0

    return-object p0
.end method

.method public static m(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;J)Landroid/view/ViewStructure;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Landroid/view/contentcapture/ContentCaptureSession;->newVirtualViewStructure(Landroid/view/autofill/AutofillId;J)Landroid/view/ViewStructure;

    move-result-object p0

    return-object p0
.end method

.method public static n(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewAppeared(Landroid/view/ViewStructure;)V

    return-void
.end method

.method public static o(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewDisappeared(Landroid/view/autofill/AutofillId;)V

    return-void
.end method

.method public static p(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewTextChanged(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V

    return-void
.end method

.method public static q(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;[J)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewsDisappeared(Landroid/view/autofill/AutofillId;[J)V

    return-void
.end method

.method public static r(I)Ljava/lang/Object;
    .locals 0

    invoke-static {p0}, LLz;->A(I)I

    move-result p0

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return-object p0

    :pswitch_0
    sget-object p0, Landroid/graphics/BlendMode;->LUMINOSITY:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_1
    sget-object p0, Landroid/graphics/BlendMode;->COLOR:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_2
    sget-object p0, Landroid/graphics/BlendMode;->SATURATION:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_3
    sget-object p0, Landroid/graphics/BlendMode;->HUE:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_4
    sget-object p0, Landroid/graphics/BlendMode;->MULTIPLY:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_5
    sget-object p0, Landroid/graphics/BlendMode;->EXCLUSION:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_6
    sget-object p0, Landroid/graphics/BlendMode;->DIFFERENCE:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_7
    sget-object p0, Landroid/graphics/BlendMode;->SOFT_LIGHT:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_8
    sget-object p0, Landroid/graphics/BlendMode;->HARD_LIGHT:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_9
    sget-object p0, Landroid/graphics/BlendMode;->COLOR_BURN:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_a
    sget-object p0, Landroid/graphics/BlendMode;->COLOR_DODGE:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_b
    sget-object p0, Landroid/graphics/BlendMode;->LIGHTEN:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_c
    sget-object p0, Landroid/graphics/BlendMode;->DARKEN:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_d
    sget-object p0, Landroid/graphics/BlendMode;->OVERLAY:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_e
    sget-object p0, Landroid/graphics/BlendMode;->SCREEN:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_f
    sget-object p0, Landroid/graphics/BlendMode;->MODULATE:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_10
    sget-object p0, Landroid/graphics/BlendMode;->PLUS:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_11
    sget-object p0, Landroid/graphics/BlendMode;->XOR:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_12
    sget-object p0, Landroid/graphics/BlendMode;->DST_ATOP:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_13
    sget-object p0, Landroid/graphics/BlendMode;->SRC_ATOP:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_14
    sget-object p0, Landroid/graphics/BlendMode;->DST_OUT:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_15
    sget-object p0, Landroid/graphics/BlendMode;->SRC_OUT:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_16
    sget-object p0, Landroid/graphics/BlendMode;->DST_IN:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_17
    sget-object p0, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_18
    sget-object p0, Landroid/graphics/BlendMode;->DST_OVER:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_19
    sget-object p0, Landroid/graphics/BlendMode;->SRC_OVER:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_1a
    sget-object p0, Landroid/graphics/BlendMode;->DST:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_1b
    sget-object p0, Landroid/graphics/BlendMode;->SRC:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_1c
    sget-object p0, Landroid/graphics/BlendMode;->CLEAR:Landroid/graphics/BlendMode;

    return-object p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static s(IIII)Landroid/graphics/Insets;
    .locals 0

    invoke-static {p0, p1, p2, p3}, Landroid/graphics/Insets;->of(IIII)Landroid/graphics/Insets;

    move-result-object p0

    return-object p0
.end method

.method public static final t(Lcom/facebook/react/bridge/ReadableArray;)Landroid/graphics/RenderEffect;
    .locals 13

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    const/4 v2, 0x0

    move-object v3, v0

    :goto_0
    if-ge v2, v1, :cond_9

    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-interface {v4}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    const/high16 v7, 0x3f800000    # 1.0f

    const/high16 v8, 0x3f000000    # 0.5f

    const v9, 0x3f13cd36

    const/4 v10, 0x0

    const-string v11, "null cannot be cast to non-null type kotlin.Double"

    sparse-switch v6, :sswitch_data_0

    goto/16 :goto_4

    :sswitch_0
    const-string v6, "dropShadow"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/facebook/react/bridge/ReadableMap;

    const-string v5, "offsetX"

    invoke-interface {v4, v5}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    double-to-float v5, v5

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    const-string v6, "offsetY"

    invoke-interface {v4, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v6

    double-to-float v6, v6

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    const-string v7, "color"

    invoke-interface {v4, v7}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_1

    invoke-interface {v4, v7}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v7

    goto :goto_1

    :cond_1
    const/high16 v7, -0x1000000

    :goto_1
    const-string v11, "standardDeviation"

    invoke-interface {v4, v11}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2

    invoke-interface {v4, v11}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v11

    double-to-float v4, v11

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    cmpl-float v11, v4, v8

    if-lez v11, :cond_2

    sub-float/2addr v4, v8

    div-float v10, v4, v9

    :cond_2
    const-string v4, "createOffsetEffect(...)"

    if-nez v3, :cond_3

    invoke-static {}, LRE;->e()Landroid/graphics/RenderEffect;

    move-result-object v3

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5, v6}, LRE;->f(FF)Landroid/graphics/RenderEffect;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    invoke-static {v3}, LRE;->k(Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v8

    invoke-static {v8, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5, v6, v3}, LRE;->D(FFLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v3, v8

    :goto_2
    new-instance v4, Landroid/graphics/BlendModeColorFilter;

    sget-object v4, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    new-instance v6, Landroid/graphics/BlendModeColorFilter;

    invoke-direct {v6, v7, v4}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    invoke-static {v6, v5}, LRE;->h(Landroid/graphics/ColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v4

    const-string v5, "createColorFilterEffect(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Li8;->d()Landroid/graphics/Shader$TileMode;

    invoke-static {v10, v10, v4}, LRE;->g(FFLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v4

    const-string v5, "createBlurEffect(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v5, Landroid/graphics/BlendMode;->SRC_OVER:Landroid/graphics/BlendMode;

    invoke-static {v4, v3}, LRE;->l(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    const-string v4, "createBlendModeEffect(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto/16 :goto_3

    :sswitch_1
    const-string v6, "hueRotate"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, LIg;->e(F)Landroid/graphics/ColorMatrix;

    move-result-object v4

    invoke-static {v4, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto/16 :goto_3

    :sswitch_2
    const-string v6, "brightness"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    new-instance v5, Landroid/graphics/ColorMatrix;

    invoke-direct {v5}, Landroid/graphics/ColorMatrix;-><init>()V

    invoke-virtual {v5, v4, v4, v4, v7}, Landroid/graphics/ColorMatrix;->setScale(FFFF)V

    invoke-static {v5, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto/16 :goto_3

    :sswitch_3
    const-string v6, "sepia"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, LIg;->g(F)Landroid/graphics/ColorMatrix;

    move-result-object v4

    invoke-static {v4, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto/16 :goto_3

    :sswitch_4
    const-string v6, "blur"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    float-to-double v5, v4

    const-wide/high16 v11, 0x3fe0000000000000L    # 0.5

    cmpg-double v5, v5, v11

    if-gtz v5, :cond_4

    move-object v3, v0

    goto/16 :goto_3

    :cond_4
    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    cmpl-float v5, v4, v8

    if-lez v5, :cond_5

    sub-float/2addr v4, v8

    div-float v10, v4, v9

    :cond_5
    if-nez v3, :cond_6

    invoke-static {}, Li8;->d()Landroid/graphics/Shader$TileMode;

    invoke-static {v10, v10}, Li8;->c(FF)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto/16 :goto_3

    :cond_6
    invoke-static {}, Li8;->d()Landroid/graphics/Shader$TileMode;

    invoke-static {v10, v10, v3}, LRE;->g(FFLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto/16 :goto_3

    :sswitch_5
    const-string v6, "contrast"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, LIg;->c(F)Landroid/graphics/ColorMatrix;

    move-result-object v4

    invoke-static {v4, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto/16 :goto_3

    :sswitch_6
    const-string v6, "grayscale"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, LIg;->d(F)Landroid/graphics/ColorMatrix;

    move-result-object v4

    invoke-static {v4, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto :goto_3

    :sswitch_7
    const-string v6, "invert"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, LIg;->f(F)Landroid/graphics/ColorMatrix;

    move-result-object v4

    invoke-static {v4, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto :goto_3

    :sswitch_8
    const-string v6, "opacity"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    new-instance v5, Landroid/graphics/ColorMatrix;

    invoke-direct {v5}, Landroid/graphics/ColorMatrix;-><init>()V

    invoke-virtual {v5, v7, v7, v7, v4}, Landroid/graphics/ColorMatrix;->setScale(FFFF)V

    invoke-static {v5, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    goto :goto_3

    :sswitch_9
    const-string v6, "saturate"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    new-instance v5, Landroid/graphics/ColorMatrix;

    invoke-direct {v5}, Landroid/graphics/ColorMatrix;-><init>()V

    invoke-virtual {v5, v4}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    invoke-static {v5, v3}, LIg;->b(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v3

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_7
    :goto_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid filter name: "

    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    return-object v3

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7e043151 -> :sswitch_9
        -0x4b8807f5 -> :sswitch_8
        -0x468de02a -> :sswitch_7
        -0x35f77b39 -> :sswitch_6
        -0x21caecfe -> :sswitch_5
        0x2e3067 -> :sswitch_4
        0x68429f6 -> :sswitch_3
        0x26a22c51 -> :sswitch_2
        0x26cbc473 -> :sswitch_1
        0x360f64ef -> :sswitch_0
    .end sparse-switch
.end method

.method public static u(Landroid/content/res/Resources$Theme;)V
    .locals 0

    invoke-virtual {p0}, Landroid/content/res/Resources$Theme;->rebase()V

    return-void
.end method

.method public static final v(Landroid/app/Activity;Lks1$a;)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/app/Activity;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method

.method public static w(Landroid/app/Notification$Builder;Z)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/app/Notification$Builder;->setAllowSystemGeneratedContextualActions(Z)Landroid/app/Notification$Builder;

    return-void
.end method

.method public static x(Landroid/graphics/Paint;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/graphics/BlendMode;

    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setBlendMode(Landroid/graphics/BlendMode;)V

    return-void
.end method

.method public static y(Landroid/app/Notification$Builder;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/app/Notification$Builder;->setBubbleMetadata(Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    return-void
.end method

.method public static z(Landroid/app/Notification$Action$Builder;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/app/Notification$Action$Builder;->setContextual(Z)Landroid/app/Notification$Action$Builder;

    return-void
.end method
