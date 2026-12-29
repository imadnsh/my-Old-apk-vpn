.class public abstract Ld92;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lib;

.field public static final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lib;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lib;-><init>(I)V

    sput-object v0, Ld92;->a:Lib;

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Ld92;->b:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final a(Landroid/text/Spannable;FFLbw2;FIZIILandroid/text/Layout$Alignment;ILandroid/text/TextPaint;)V
    .locals 17

    move-object/from16 v0, p0

    move/from16 v12, p5

    move-object/from16 v11, p11

    const-string v1, "alignment"

    move-object/from16 v7, p9

    invoke-static {v7, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "paint"

    invoke-static {v11, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v11}, Ld92;->j(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object v1

    const/4 v9, 0x0

    const/4 v10, -0x1

    sget-object v3, Lbw2;->b:Lbw2;

    move/from16 v2, p1

    move/from16 v4, p6

    move/from16 v5, p7

    move/from16 v6, p8

    move/from16 v8, p10

    invoke-static/range {v0 .. v11}, Ld92;->d(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLbw2;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;

    move-result-object v9

    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    goto :goto_0

    :cond_0
    move/from16 v2, p4

    :goto_0
    float-to-int v13, v2

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v2

    const/4 v14, 0x0

    const-class v15, Lqy1;

    invoke-interface {v0, v14, v2, v15}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lqy1;

    invoke-static {v2}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v2

    move v4, v13

    :goto_1
    invoke-virtual {v2}, Li1;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {v2}, Li1;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lqy1;

    invoke-virtual {v5}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    goto :goto_1

    :cond_1
    move v2, v4

    :goto_2
    if-le v2, v13, :cond_8

    const/4 v5, -0x1

    const/4 v6, 0x1

    if-eq v12, v5, :cond_3

    if-eqz v12, :cond_3

    invoke-virtual {v9}, Landroid/text/Layout;->getLineCount()I

    move-result v5

    if-gt v5, v12, :cond_2

    goto :goto_3

    :cond_2
    move-object/from16 v7, p3

    goto :goto_4

    :cond_3
    :goto_3
    sget-object v5, Lbw2;->a:Lbw2;

    move-object/from16 v7, p3

    if-eq v7, v5, :cond_4

    invoke-virtual {v9}, Landroid/text/Layout;->getHeight()I

    move-result v5

    int-to-float v5, v5

    cmpl-float v5, v5, p2

    if-gtz v5, :cond_5

    :cond_4
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-ne v5, v6, :cond_8

    invoke-virtual {v9, v14}, Landroid/text/Layout;->getLineWidth(I)F

    move-result v5

    cmpl-float v5, v5, p1

    if-lez v5, :cond_8

    :cond_5
    :goto_4
    int-to-float v5, v6

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    float-to-int v5, v5

    invoke-static {v6, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    sub-int/2addr v2, v5

    int-to-float v5, v2

    int-to-float v6, v4

    div-float/2addr v5, v6

    invoke-virtual {v11}, Landroid/graphics/Paint;->getTextSize()F

    move-result v6

    mul-float/2addr v6, v5

    float-to-int v6, v6

    invoke-static {v6, v13}, Ljava/lang/Math;->max(II)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v11, v6}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v6

    invoke-interface {v0, v14, v6, v15}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Lqy1;

    invoke-static {v6}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v6

    :goto_5
    invoke-virtual {v6}, Li1;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-virtual {v6}, Li1;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lqy1;

    new-instance v9, Lqy1;

    invoke-virtual {v8}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v10

    int-to-float v10, v10

    mul-float/2addr v10, v5

    float-to-int v10, v10

    invoke-static {v10, v13}, Ljava/lang/Math;->max(II)I

    move-result v10

    invoke-direct {v9, v10}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    invoke-interface {v0, v8}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v10

    invoke-interface {v0, v8}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v14

    move-object/from16 v16, v1

    invoke-interface {v0, v8}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    move-result v1

    invoke-interface {v0, v9, v10, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    invoke-interface {v0, v8}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    move-object/from16 v1, v16

    const/4 v14, 0x0

    goto :goto_5

    :cond_6
    move-object/from16 v16, v1

    if-eqz v16, :cond_7

    invoke-static {v0, v11}, Ld92;->j(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object v1

    goto :goto_6

    :cond_7
    move-object/from16 v1, v16

    :goto_6
    const/4 v9, 0x0

    const/4 v10, -0x1

    move/from16 v5, p7

    move/from16 v6, p8

    move-object/from16 v7, p9

    move/from16 v8, p10

    move v14, v2

    move/from16 v16, v4

    move/from16 v2, p1

    move/from16 v4, p6

    invoke-static/range {v0 .. v11}, Ld92;->d(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLbw2;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;

    move-result-object v9

    move-object/from16 v0, p0

    move-object/from16 v11, p11

    move v2, v14

    move/from16 v4, v16

    const/4 v14, 0x0

    goto/16 :goto_2

    :cond_8
    return-void
.end method

.method public static b(Landroid/text/Layout;FLbw2;I)F
    .locals 1

    sget-object v0, Lbw2;->b:Lbw2;

    if-eq p2, v0, :cond_1

    add-int/lit8 p3, p3, -0x1

    invoke-virtual {p0, p3}, Landroid/text/Layout;->getLineBottom(I)I

    move-result p0

    int-to-float p0, p0

    sget-object p3, Lbw2;->c:Lbw2;

    if-ne p2, p3, :cond_0

    cmpl-float p2, p0, p1

    if-lez p2, :cond_0

    goto :goto_0

    :cond_0
    return p0

    :cond_1
    :goto_0
    return p1
.end method

.method public static c(Landroid/text/Layout;I)I
    .locals 1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/text/Layout;->getLineCount()I

    move-result p0

    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    return p0

    :cond_0
    invoke-virtual {p0}, Landroid/text/Layout;->getLineCount()I

    move-result p0

    return p0
.end method

.method public static d(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLbw2;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;
    .locals 3

    if-eqz p1, :cond_0

    sget-object v0, Lbw2;->a:Lbw2;

    if-eq p3, v0, :cond_1

    iget v0, p1, Landroid/text/BoringLayout$Metrics;->width:I

    int-to-float v0, v0

    float-to-double v1, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-float v1, v1

    cmpg-float v0, v0, v1

    if-gtz v0, :cond_0

    goto :goto_0

    :cond_0
    move p1, p4

    move-object p4, p7

    move-object p7, p11

    goto :goto_3

    :cond_1
    :goto_0
    sget-object p5, Lbw2;->b:Lbw2;

    if-ne p3, p5, :cond_2

    float-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Math;->floor(D)D

    move-result-wide p2

    double-to-float p2, p2

    float-to-int p2, p2

    :goto_1
    move p5, p2

    move-object p6, p7

    goto :goto_2

    :cond_2
    iget p2, p1, Landroid/text/BoringLayout$Metrics;->width:I

    goto :goto_1

    :goto_2
    const/high16 p7, 0x3f800000    # 1.0f

    const/4 p8, 0x0

    move-object p3, p0

    move-object p9, p1

    move p10, p4

    move-object p4, p11

    invoke-static/range {p3 .. p10}, Landroid/text/BoringLayout;->make(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFLandroid/text/BoringLayout$Metrics;Z)Landroid/text/BoringLayout;

    move-result-object p0

    const-string p1, "make(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :goto_3
    invoke-static {p0, p7}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;Landroid/text/TextPaint;)F

    move-result p11

    float-to-double v0, p11

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-float p11, v0

    float-to-int p11, p11

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    const/4 v0, 0x1

    if-eq p3, v0, :cond_4

    const/4 v0, 0x2

    if-eq p3, v0, :cond_3

    goto :goto_4

    :cond_3
    float-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Math;->floor(D)D

    move-result-wide p2

    double-to-float p2, p2

    float-to-int p2, p2

    invoke-static {p11, p2}, Ljava/lang/Math;->min(II)I

    move-result p11

    goto :goto_4

    :cond_4
    float-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Math;->floor(D)D

    move-result-wide p2

    double-to-float p2, p2

    float-to-int p11, p2

    :goto_4
    const/4 p2, 0x0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p3

    invoke-static {p0, p2, p3, p7, p11}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    invoke-virtual {p0, p4}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    const/4 p2, 0x0

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p0, p2, p3}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    invoke-virtual {p0, p5}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    invoke-virtual {p0, p6}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    const-string p1, "setHyphenationFrequency(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, -0x1

    if-eq p10, p1, :cond_5

    if-eqz p10, :cond_5

    invoke-virtual {p0, p9}, Landroid/text/StaticLayout$Builder;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, p10}, Landroid/text/StaticLayout$Builder;->setMaxLines(I)Landroid/text/StaticLayout$Builder;

    :cond_5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p0, p8}, Landroid/text/StaticLayout$Builder;->setJustificationMode(I)Landroid/text/StaticLayout$Builder;

    const/16 p2, 0x1c

    if-lt p1, p2, :cond_6

    invoke-static {p0}, LFo1;->y(Landroid/text/StaticLayout$Builder;)V

    :cond_6
    invoke-virtual {p0}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    move-result-object p0

    const-string p1, "build(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static e(Landroid/text/Spannable;Landroid/text/TextPaint;LCV0;LCV0;FLbw2;FLbw2;)Landroid/text/Layout;
    .locals 18

    move-object/from16 v0, p3

    invoke-static/range {p0 .. p1}, Ld92;->j(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object v1

    const/4 v2, 0x2

    invoke-interface {v0, v2}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_0

    const-string v6, "balanced"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2

    const-string v6, "simple"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    :cond_0
    move v13, v5

    goto :goto_0

    :cond_1
    move v13, v4

    goto :goto_0

    :cond_2
    move v13, v2

    :goto_0
    const/4 v3, 0x4

    invoke-interface {v0, v3}, LCV0;->h(I)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v0, v3}, LCV0;->getBoolean(I)Z

    move-result v3

    move v12, v3

    goto :goto_1

    :cond_3
    move v12, v5

    :goto_1
    const/4 v3, 0x5

    invoke-interface {v0, v3}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    const-string v6, "normal"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    const-string v6, "none"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    move v14, v2

    goto :goto_2

    :cond_4
    move v14, v4

    goto :goto_2

    :cond_5
    move v14, v5

    :goto_2
    const/4 v3, 0x3

    invoke-interface {v0, v3}, LCV0;->h(I)Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v0, v3}, LCV0;->getBoolean(I)Z

    move-result v6

    goto :goto_3

    :cond_6
    move v6, v4

    :goto_3
    invoke-interface {v0, v4}, LCV0;->h(I)Z

    move-result v7

    const/4 v8, -0x1

    if-eqz v7, :cond_7

    invoke-interface {v0, v4}, LCV0;->getInt(I)I

    move-result v7

    move v10, v7

    goto :goto_4

    :cond_7
    move v10, v8

    :goto_4
    invoke-interface {v0, v5}, LCV0;->h(I)Z

    move-result v7

    const/4 v9, 0x0

    if-eqz v7, :cond_c

    invoke-interface {v0, v5}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_c

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v11

    sparse-switch v11, :sswitch_data_0

    :goto_5
    move v2, v8

    goto :goto_6

    :sswitch_0
    const-string v2, "tail"

    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_5

    :cond_8
    move v2, v3

    goto :goto_6

    :sswitch_1
    const-string v3, "head"

    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_5

    :sswitch_2
    const-string v2, "clip"

    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_5

    :cond_9
    move v2, v5

    goto :goto_6

    :sswitch_3
    const-string v2, "middle"

    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    goto :goto_5

    :cond_a
    move v2, v4

    :cond_b
    :goto_6
    packed-switch v2, :pswitch_data_0

    goto :goto_7

    :pswitch_0
    sget-object v9, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    goto :goto_7

    :pswitch_1
    sget-object v9, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    goto :goto_7

    :pswitch_2
    sget-object v9, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    :cond_c
    :goto_7
    :pswitch_3
    move-object v2, v9

    invoke-static/range {p2 .. p2}, Ld92;->i(LCV0;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v7, p0

    move-object/from16 v8, p2

    invoke-static {v8, v7, v3}, Ld92;->h(LCV0;Landroid/text/Spannable;Ljava/lang/String;)Landroid/text/Layout$Alignment;

    move-result-object v15

    if-eqz v3, :cond_d

    const-string v8, "justified"

    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    move v8, v5

    goto :goto_8

    :cond_d
    move v8, v4

    :goto_8
    if-eqz v6, :cond_f

    const/4 v3, 0x6

    invoke-interface {v0, v3}, LCV0;->h(I)Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-interface {v0, v3}, LCV0;->getDouble(I)D

    move-result-wide v3

    double-to-float v0, v3

    :goto_9
    move-object/from16 v17, p1

    move-object/from16 v9, p7

    move-object v6, v7

    move/from16 v16, v8

    move v11, v10

    move/from16 v7, p4

    move/from16 v8, p6

    move v10, v0

    goto :goto_a

    :cond_e
    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_9

    :goto_a
    invoke-static/range {v6 .. v17}, Ld92;->a(Landroid/text/Spannable;FFLbw2;FIZIILandroid/text/Layout$Alignment;ILandroid/text/TextPaint;)V

    move v10, v11

    move/from16 v8, v16

    move-object/from16 v0, p0

    move-object/from16 v3, p5

    move-object v9, v2

    move v4, v12

    move v5, v13

    move v6, v14

    move-object v7, v15

    move-object/from16 v11, p1

    :goto_b
    move/from16 v2, p4

    goto :goto_c

    :cond_f
    move-object/from16 v0, p0

    move-object/from16 v11, p1

    move-object/from16 v3, p5

    move-object v9, v2

    move v4, v12

    move v5, v13

    move v6, v14

    move-object v7, v15

    goto :goto_b

    :goto_c
    invoke-static/range {v0 .. v11}, Ld92;->d(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLbw2;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;

    move-result-object v0

    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x4009266b -> :sswitch_3
        0x2ea350 -> :sswitch_2
        0x30cde0 -> :sswitch_1
        0x363450 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;FLbw2;FLbw2;LLC1;)Landroid/text/Layout;
    .locals 5

    invoke-static {p0, p1, p7}, Ld92;->g(Landroid/content/Context;LCV0;LLC1;)Landroid/text/Spannable;

    move-result-object p7

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->h(I)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-class p0, LCC1;

    invoke-interface {p7, v1, v1, p0}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [LCC1;

    aget-object p0, p0, v1

    iget-object p0, p0, LCC1;->a:Landroid/text/TextPaint;

    move-object v4, p1

    move-object p1, p0

    move-object p0, p7

    move-object p7, p6

    move p6, p5

    move-object p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, v4

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->A(I)LCV0;

    move-result-object v0

    invoke-static {v0}, LT62;->a(LCV0;)LT62;

    move-result-object v0

    sget-object v2, Ld92;->a:Lib;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_1

    check-cast v2, Landroid/text/TextPaint;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    const/high16 v3, 0x41400000    # 12.0f

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    const/4 v1, 0x0

    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setTextSkewX(F)V

    invoke-static {v2, v0, p0}, Ld92;->m(Landroid/text/TextPaint;LT62;Landroid/content/Context;)V

    move-object p0, p7

    move-object p7, p6

    move p6, p5

    move-object p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, v2

    :goto_0
    invoke-static/range {p0 .. p7}, Ld92;->e(Landroid/text/Spannable;Landroid/text/TextPaint;LCV0;LCV0;FLbw2;FLbw2;)Landroid/text/Layout;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static g(Landroid/content/Context;LCV0;LLC1;)Landroid/text/Spannable;
    .locals 30

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-string v2, "context"

    move-object/from16 v3, p0

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "attributedString"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x3

    invoke-interface {v0, v2}, LCV0;->h(I)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v0, v2}, LCV0;->getInt(I)I

    move-result v0

    sget-object v1, Ld92;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, Landroid/text/Spannable;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    sget-object v4, LZI;->f:LIA1;

    check-cast v4, LJA1;

    invoke-virtual {v4}, LJA1;->enableAndroidTextMeasurementOptimizations()Z

    move-result v4

    const-string v6, "getAssets(...)"

    sget-object v7, Lty1;->d:Lty1;

    sget-object v8, Luy1;->a:Luy1;

    const/4 v9, 0x5

    const/4 v13, 0x0

    const/4 v14, 0x1

    const/4 v15, 0x2

    if-eqz v4, :cond_18

    invoke-interface {v0, v15}, LCV0;->A(I)LCV0;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v16, 0x0

    new-instance v11, Ljava/util/ArrayList;

    invoke-interface {v0}, LCV0;->getCount()I

    move-result v10

    invoke-direct {v11, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, LCV0;->getCount()I

    move-result v10

    move v5, v13

    :goto_0
    if-ge v5, v10, :cond_6

    invoke-interface {v0, v5}, LCV0;->A(I)LCV0;

    move-result-object v12

    invoke-interface {v12, v9}, LCV0;->A(I)LCV0;

    move-result-object v18

    invoke-static/range {v18 .. v18}, LT62;->a(LCV0;)LT62;

    move-result-object v9

    sget-object v18, LJ92;->a:Lf91;

    invoke-interface {v12, v13}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object v2

    iget-object v13, v9, LT62;->m:LJ92;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v13}, Lf91;->e(Ljava/lang/String;LJ92;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v19, Lb92;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v21

    invoke-interface {v12, v14}, LCV0;->h(I)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v12, v14}, LCV0;->getInt(I)I

    move-result v2

    move/from16 v22, v2

    goto :goto_1

    :cond_2
    const/16 v22, -0x1

    :goto_1
    invoke-interface {v12, v15}, LCV0;->h(I)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v12, v15}, LCV0;->getBoolean(I)Z

    move-result v2

    if-eqz v2, :cond_3

    move/from16 v23, v14

    :goto_2
    const/4 v2, 0x3

    goto :goto_3

    :cond_3
    const/16 v23, 0x0

    goto :goto_2

    :goto_3
    invoke-interface {v12, v2}, LCV0;->h(I)Z

    move-result v13

    const-wide/high16 v24, 0x7ff8000000000000L    # Double.NaN

    if-eqz v13, :cond_4

    invoke-interface {v12, v2}, LCV0;->getDouble(I)D

    move-result-wide v26

    :goto_4
    const/4 v2, 0x4

    goto :goto_5

    :cond_4
    move-wide/from16 v26, v24

    goto :goto_4

    :goto_5
    invoke-interface {v12, v2}, LCV0;->h(I)Z

    move-result v13

    if-eqz v13, :cond_5

    invoke-interface {v12, v2}, LCV0;->getDouble(I)D

    move-result-wide v24

    :cond_5
    move-wide/from16 v28, v26

    move-wide/from16 v26, v24

    move-wide/from16 v24, v28

    move-object/from16 v20, v9

    invoke-direct/range {v19 .. v27}, Lb92;-><init>(LT62;IIZDD)V

    move-object/from16 v2, v19

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    const/4 v2, 0x3

    const/4 v9, 0x5

    const/4 v13, 0x0

    goto :goto_0

    :cond_6
    new-instance v0, Landroid/text/SpannableString;

    invoke-direct {v0, v4}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const-string v4, "iterator(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v13, 0x0

    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_16

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "next(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lb92;

    iget v5, v4, Lb92;->c:I

    iget-object v9, v4, Lb92;->a:LT62;

    iget v10, v4, Lb92;->b:I

    add-int/2addr v10, v13

    if-nez v13, :cond_7

    const/16 v11, 0x12

    goto :goto_7

    :cond_7
    const/16 v11, 0x22

    :goto_7
    iget-boolean v12, v4, Lb92;->d:Z

    if-eqz v12, :cond_8

    new-instance v9, LI82;

    iget-wide v14, v4, Lb92;->e:D

    double-to-float v12, v14

    const/high16 v14, 0x7fc00000    # Float.NaN

    invoke-static {v12, v14}, Lth0;->Y(FF)F

    move-result v12

    float-to-int v12, v12

    move-object/from16 p1, v2

    iget-wide v2, v4, Lb92;->f:D

    double-to-float v2, v2

    invoke-static {v2, v14}, Lth0;->Y(FF)F

    move-result v2

    float-to-int v2, v2

    invoke-direct {v9, v5, v12, v2}, LI82;-><init>(III)V

    invoke-virtual {v0, v9, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    goto/16 :goto_a

    :cond_8
    move-object/from16 p1, v2

    iget-object v2, v9, LT62;->u:Luy1;

    if-eqz v2, :cond_9

    if-ne v2, v8, :cond_a

    goto :goto_8

    :cond_9
    iget-object v2, v9, LT62;->t:Lty1;

    if-ne v2, v7, :cond_a

    :goto_8
    new-instance v2, LZy1;

    invoke-direct {v2, v5}, LZy1;-><init>(I)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_a
    iget-boolean v2, v9, LT62;->b:Z

    if-eqz v2, :cond_b

    new-instance v2, Lyz1;

    iget v3, v9, LT62;->e:I

    invoke-direct {v2, v3}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_b
    iget-boolean v2, v9, LT62;->f:Z

    if-eqz v2, :cond_c

    new-instance v2, LTy1;

    iget v3, v9, LT62;->g:I

    invoke-direct {v2, v3}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_c
    iget v2, v9, LT62;->h:F

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_d

    new-instance v2, LkB1;

    iget v3, v9, LT62;->h:F

    invoke-direct {v2, v3}, LkB1;-><init>(F)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_d
    invoke-virtual {v9}, LT62;->d()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_e

    new-instance v2, LtI;

    invoke-virtual {v9}, LT62;->d()F

    move-result v3

    invoke-direct {v2, v3}, LtI;-><init>(F)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_e
    new-instance v2, Lqy1;

    iget v3, v9, LT62;->i:I

    invoke-direct {v2, v3}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    iget v2, v9, LT62;->v:I

    const/4 v3, -0x1

    if-ne v2, v3, :cond_f

    iget v2, v9, LT62;->w:I

    if-ne v2, v3, :cond_f

    iget-object v2, v9, LT62;->x:Ljava/lang/String;

    if-eqz v2, :cond_10

    :cond_f
    new-instance v17, LxI;

    iget v2, v9, LT62;->v:I

    iget v3, v9, LT62;->w:I

    iget-object v4, v9, LT62;->y:Ljava/lang/String;

    iget-object v12, v9, LT62;->x:Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v14

    invoke-static {v14, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v18, v2

    move/from16 v19, v3

    move-object/from16 v20, v4

    move-object/from16 v21, v12

    move-object/from16 v22, v14

    invoke-direct/range {v17 .. v22}, LxI;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    move-object/from16 v2, v17

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_10
    iget-boolean v2, v9, LT62;->r:Z

    if-eqz v2, :cond_11

    new-instance v2, LMC1;

    invoke-direct {v2}, Landroid/text/style/UnderlineSpan;-><init>()V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_11
    iget-boolean v2, v9, LT62;->s:Z

    if-eqz v2, :cond_12

    new-instance v2, LhC1;

    invoke-direct {v2}, Landroid/text/style/StrikethroughSpan;-><init>()V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_12
    iget v2, v9, LT62;->n:F

    cmpg-float v2, v2, v16

    if-nez v2, :cond_13

    iget v2, v9, LT62;->o:F

    cmpg-float v2, v2, v16

    if-nez v2, :cond_13

    iget v2, v9, LT62;->p:F

    cmpg-float v2, v2, v16

    if-nez v2, :cond_13

    goto :goto_9

    :cond_13
    iget v2, v9, LT62;->q:I

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v2

    if-eqz v2, :cond_14

    new-instance v2, LxS1;

    iget v3, v9, LT62;->n:F

    iget v4, v9, LT62;->o:F

    iget v12, v9, LT62;->p:F

    iget v14, v9, LT62;->q:I

    invoke-direct {v2, v3, v4, v12, v14}, LxS1;-><init>(FFFI)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_14
    :goto_9
    invoke-virtual {v9}, LT62;->b()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_15

    new-instance v2, LuI;

    invoke-virtual {v9}, LT62;->b()F

    move-result v3

    invoke-direct {v2, v3}, LuI;-><init>(F)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_15
    new-instance v2, LsC1;

    invoke-direct {v2, v5}, LsC1;-><init>(I)V

    invoke-virtual {v0, v2, v13, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :goto_a
    move-object/from16 v3, p0

    move-object/from16 v2, p1

    move v13, v10

    goto/16 :goto_6

    :cond_16
    if-eqz v1, :cond_17

    invoke-interface {v1, v0}, LLC1;->onPostProcessSpannable(Landroid/text/Spannable;)V

    :cond_17
    return-object v0

    :cond_18
    const/16 v16, 0x0

    new-instance v2, Landroid/text/SpannableStringBuilder;

    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v15}, LCV0;->A(I)LCV0;

    move-result-object v0

    invoke-interface {v0}, LCV0;->getCount()I

    move-result v4

    const/4 v5, 0x0

    :goto_b
    if-ge v5, v4, :cond_29

    invoke-interface {v0, v5}, LCV0;->A(I)LCV0;

    move-result-object v9

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v10

    const/4 v11, 0x5

    invoke-interface {v9, v11}, LCV0;->A(I)LCV0;

    move-result-object v12

    invoke-static {v12}, LT62;->a(LCV0;)LT62;

    move-result-object v12

    sget-object v13, LJ92;->a:Lf91;

    const/4 v11, 0x0

    invoke-interface {v9, v11}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object v15

    iget-object v11, v12, LT62;->m:LJ92;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v15, v11}, Lf91;->e(Ljava/lang/String;LJ92;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v11

    invoke-interface {v9, v14}, LCV0;->h(I)Z

    move-result v13

    if-eqz v13, :cond_19

    invoke-interface {v9, v14}, LCV0;->getInt(I)I

    move-result v13

    :goto_c
    const/4 v15, 0x2

    goto :goto_d

    :cond_19
    const/4 v13, -0x1

    goto :goto_c

    :goto_d
    invoke-interface {v9, v15}, LCV0;->h(I)Z

    move-result v18

    if-eqz v18, :cond_1a

    invoke-interface {v9, v15}, LCV0;->getBoolean(I)Z

    move-result v18

    if-eqz v18, :cond_1a

    move/from16 v18, v14

    const/4 v14, 0x3

    invoke-interface {v9, v14}, LCV0;->getDouble(I)D

    move-result-wide v10

    double-to-float v10, v10

    const/high16 v11, 0x7fc00000    # Float.NaN

    invoke-static {v10, v11}, Lth0;->Y(FF)F

    move-result v10

    const/4 v12, 0x4

    invoke-interface {v9, v12}, LCV0;->getDouble(I)D

    move-result-wide v14

    double-to-float v9, v14

    invoke-static {v9, v11}, Lth0;->Y(FF)F

    move-result v9

    new-instance v14, LfS1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v15

    add-int/lit8 v15, v15, -0x1

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v11

    new-instance v12, LI82;

    float-to-int v10, v10

    float-to-int v9, v9

    invoke-direct {v12, v13, v10, v9}, LI82;-><init>(III)V

    invoke-direct {v14, v15, v11, v12}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v25, v0

    move/from16 v19, v4

    move/from16 v20, v5

    const/16 v17, 0x4

    goto/16 :goto_12

    :cond_1a
    move/from16 v18, v14

    const/high16 v14, 0x7fc00000    # Float.NaN

    const/16 v17, 0x4

    if-lt v11, v10, :cond_28

    iget-object v9, v12, LT62;->u:Luy1;

    if-eqz v9, :cond_1b

    if-ne v9, v8, :cond_1c

    goto :goto_e

    :cond_1b
    iget-object v9, v12, LT62;->t:Lty1;

    if-ne v9, v7, :cond_1c

    :goto_e
    new-instance v9, LfS1;

    new-instance v15, LZy1;

    invoke-direct {v15, v13}, LZy1;-><init>(I)V

    invoke-direct {v9, v10, v11, v15}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1c
    iget-boolean v9, v12, LT62;->b:Z

    if-eqz v9, :cond_1d

    new-instance v9, LfS1;

    new-instance v15, Lyz1;

    iget v14, v12, LT62;->e:I

    invoke-direct {v15, v14}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-direct {v9, v10, v11, v15}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1d
    iget-boolean v9, v12, LT62;->f:Z

    if-eqz v9, :cond_1e

    new-instance v9, LfS1;

    new-instance v14, LTy1;

    iget v15, v12, LT62;->g:I

    invoke-direct {v14, v15}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    invoke-direct {v9, v10, v11, v14}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1e
    iget v9, v12, LT62;->h:F

    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_1f

    new-instance v9, LfS1;

    new-instance v14, LkB1;

    iget v15, v12, LT62;->h:F

    invoke-direct {v14, v15}, LkB1;-><init>(F)V

    invoke-direct {v9, v10, v11, v14}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1f
    invoke-virtual {v12}, LT62;->d()F

    move-result v9

    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_20

    new-instance v9, LfS1;

    new-instance v14, LtI;

    invoke-virtual {v12}, LT62;->d()F

    move-result v15

    invoke-direct {v14, v15}, LtI;-><init>(F)V

    invoke-direct {v9, v10, v11, v14}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_20
    new-instance v9, LfS1;

    new-instance v14, Lqy1;

    iget v15, v12, LT62;->i:I

    invoke-direct {v14, v15}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    invoke-direct {v9, v10, v11, v14}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v9, v12, LT62;->v:I

    const/4 v14, -0x1

    if-ne v9, v14, :cond_22

    iget v9, v12, LT62;->w:I

    if-ne v9, v14, :cond_22

    iget-object v9, v12, LT62;->x:Ljava/lang/String;

    if-eqz v9, :cond_21

    goto :goto_f

    :cond_21
    move-object/from16 v25, v0

    goto :goto_10

    :cond_22
    :goto_f
    new-instance v9, LfS1;

    new-instance v19, LxI;

    iget v15, v12, LT62;->v:I

    iget v14, v12, LT62;->w:I

    move-object/from16 v25, v0

    iget-object v0, v12, LT62;->y:Ljava/lang/String;

    move-object/from16 v22, v0

    iget-object v0, v12, LT62;->x:Ljava/lang/String;

    move-object/from16 v23, v0

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v24, v0

    move/from16 v21, v14

    move/from16 v20, v15

    invoke-direct/range {v19 .. v24}, LxI;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    move-object/from16 v0, v19

    invoke-direct {v9, v10, v11, v0}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_10
    iget-boolean v0, v12, LT62;->r:Z

    if-eqz v0, :cond_23

    new-instance v0, LfS1;

    new-instance v9, LMC1;

    invoke-direct {v9}, Landroid/text/style/UnderlineSpan;-><init>()V

    invoke-direct {v0, v10, v11, v9}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_23
    iget-boolean v0, v12, LT62;->s:Z

    if-eqz v0, :cond_24

    new-instance v0, LfS1;

    new-instance v9, LhC1;

    invoke-direct {v9}, Landroid/text/style/StrikethroughSpan;-><init>()V

    invoke-direct {v0, v10, v11, v9}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_24
    iget v0, v12, LT62;->n:F

    cmpg-float v0, v0, v16

    if-nez v0, :cond_26

    iget v0, v12, LT62;->o:F

    cmpg-float v0, v0, v16

    if-nez v0, :cond_26

    iget v0, v12, LT62;->p:F

    cmpg-float v0, v0, v16

    if-nez v0, :cond_26

    :cond_25
    move/from16 v19, v4

    move/from16 v20, v5

    goto :goto_11

    :cond_26
    iget v0, v12, LT62;->q:I

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    if-eqz v0, :cond_25

    new-instance v0, LfS1;

    new-instance v9, LxS1;

    iget v14, v12, LT62;->n:F

    iget v15, v12, LT62;->o:F

    move/from16 v19, v4

    iget v4, v12, LT62;->p:F

    move/from16 v20, v5

    iget v5, v12, LT62;->q:I

    invoke-direct {v9, v14, v15, v4, v5}, LxS1;-><init>(FFFI)V

    invoke-direct {v0, v10, v11, v9}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_11
    invoke-virtual {v12}, LT62;->b()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_27

    new-instance v0, LfS1;

    new-instance v4, LuI;

    invoke-virtual {v12}, LT62;->b()F

    move-result v5

    invoke-direct {v4, v5}, LuI;-><init>(F)V

    invoke-direct {v0, v10, v11, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_27
    new-instance v0, LfS1;

    new-instance v4, LsC1;

    invoke-direct {v4, v13}, LsC1;-><init>(I)V

    invoke-direct {v0, v10, v11, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_28
    move-object/from16 v25, v0

    move/from16 v19, v4

    move/from16 v20, v5

    :goto_12
    add-int/lit8 v5, v20, 0x1

    move/from16 v14, v18

    move/from16 v4, v19

    move-object/from16 v0, v25

    const/4 v15, 0x2

    goto/16 :goto_b

    :cond_29
    move/from16 v18, v14

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v13, 0x0

    :goto_13
    if-ge v13, v0, :cond_2a

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    sub-int/2addr v4, v13

    add-int/lit8 v4, v4, -0x1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LfS1;

    invoke-virtual {v4, v2, v13}, LfS1;->a(Landroid/text/SpannableStringBuilder;I)V

    add-int/lit8 v13, v13, 0x1

    goto :goto_13

    :cond_2a
    if-eqz v1, :cond_2b

    invoke-interface {v1, v2}, LLC1;->onPostProcessSpannable(Landroid/text/Spannable;)V

    :cond_2b
    return-object v2
.end method

.method public static h(LCV0;Landroid/text/Spannable;Ljava/lang/String;)Landroid/text/Layout$Alignment;
    .locals 3

    invoke-static {p0}, Ld92;->k(LCV0;)Z

    move-result p0

    sget-object v0, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v2, 0x0

    invoke-interface {v0, p1, v2, v1}, Landroid/text/TextDirectionHeuristic;->isRtl(Ljava/lang/CharSequence;II)Z

    move-result p1

    if-eq p0, p1, :cond_0

    const/4 v2, 0x1

    :cond_0
    if-eqz v2, :cond_1

    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    goto :goto_0

    :cond_1
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    :goto_0
    if-nez p2, :cond_2

    goto :goto_1

    :cond_2
    const-string p1, "center"

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    return-object p0

    :cond_3
    const-string p1, "right"

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    if-eqz v2, :cond_4

    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    return-object p0

    :cond_4
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    :cond_5
    :goto_1
    return-object p0
.end method

.method public static i(LCV0;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x2

    invoke-interface {p0, v0}, LCV0;->h(I)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0, v0}, LCV0;->A(I)LCV0;

    move-result-object p0

    invoke-interface {p0}, LCV0;->getCount()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-interface {p0, v0}, LCV0;->A(I)LCV0;

    move-result-object p0

    const/4 v0, 0x5

    invoke-interface {p0, v0}, LCV0;->A(I)LCV0;

    move-result-object p0

    const/16 v0, 0xc

    invoke-interface {p0, v0}, LCV0;->h(I)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0, v0}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static j(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_0

    invoke-static {p0, p1}, Landroid/text/BoringLayout;->isBoring(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object v0, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    invoke-static {p0, p1}, LC02;->i(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object p0

    return-object p0
.end method

.method public static k(LCV0;)Z
    .locals 3

    const-string v0, "attributedString"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    invoke-interface {p0, v0}, LCV0;->h(I)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0, v0}, LCV0;->A(I)LCV0;

    move-result-object p0

    invoke-interface {p0}, LCV0;->getCount()I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p0, v2}, LCV0;->A(I)LCV0;

    move-result-object p0

    const/4 v0, 0x5

    invoke-interface {p0, v0}, LCV0;->A(I)LCV0;

    move-result-object p0

    const/16 v0, 0x17

    invoke-interface {p0, v0}, LCV0;->h(I)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {p0, v0}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LT62;->c(Ljava/lang/String;)I

    move-result p0

    const/4 v0, 0x1

    if-ne p0, v0, :cond_3

    return v0

    :cond_3
    :goto_0
    return v2
.end method

.method public static l(Landroid/text/Layout;Landroid/text/Spanned;FIIFLa92;)I
    .locals 9

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const-class v1, LI82;

    invoke-interface {p1, p4, v0, v1}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v0

    invoke-interface {p1, p4, v0, v1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p4

    check-cast p4, [LI82;

    array-length v1, p4

    const/4 v2, 0x0

    if-nez v1, :cond_0

    iput-boolean v2, p6, La92;->a:Z

    return v0

    :cond_0
    array-length v1, p4

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1

    move v1, v3

    goto :goto_0

    :cond_1
    move v1, v2

    :goto_0
    invoke-static {v1}, LR81;->k(Z)V

    aget-object p4, p4, v2

    invoke-interface {p1, p4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v1

    invoke-virtual {p0, v1}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v4

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v5

    if-lez v5, :cond_2

    move v5, v3

    goto :goto_1

    :cond_2
    move v5, v2

    :goto_1
    if-gt v4, p3, :cond_b

    if-eqz v5, :cond_3

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineStart(I)I

    move-result p3

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v5

    add-int/2addr v5, p3

    if-lt v1, v5, :cond_3

    goto/16 :goto_6

    :cond_3
    iget p3, p4, LI82;->b:I

    int-to-float p3, p3

    iget v5, p4, LI82;->c:I

    int-to-float v5, v5

    invoke-virtual {p0, v1}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v6

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v7

    const/4 v8, -0x1

    if-ne v7, v8, :cond_4

    move v2, v3

    :cond_4
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    sub-int/2addr v7, v3

    if-ne v1, v7, :cond_7

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_5

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v1

    sub-int/2addr v1, v3

    invoke-interface {p1, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result p1

    const/16 v1, 0xa

    if-ne p1, v1, :cond_5

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineMax(I)F

    move-result p1

    goto :goto_2

    :cond_5
    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineWidth(I)F

    move-result p1

    :goto_2
    if-eqz v2, :cond_6

    sub-float/2addr p2, p1

    goto :goto_5

    :cond_6
    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineRight(I)F

    move-result p1

    sub-float p2, p1, p3

    goto :goto_5

    :cond_7
    if-ne v2, v6, :cond_8

    invoke-virtual {p0, v1}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result p1

    goto :goto_3

    :cond_8
    invoke-virtual {p0, v1}, Landroid/text/Layout;->getSecondaryHorizontal(I)F

    move-result p1

    :goto_3
    if-eqz v2, :cond_9

    if-nez v6, :cond_9

    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineRight(I)F

    move-result v1

    sub-float/2addr v1, p1

    sub-float/2addr p2, v1

    goto :goto_4

    :cond_9
    move p2, p1

    :goto_4
    if-eqz v6, :cond_a

    sub-float/2addr p2, p3

    :cond_a
    :goto_5
    invoke-virtual {p0, v4}, Landroid/text/Layout;->getLineBaseline(I)I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, v5

    iput p0, p6, La92;->b:F

    iput p2, p6, La92;->c:F

    goto :goto_7

    :cond_b
    :goto_6
    const/high16 p0, 0x7fc00000    # Float.NaN

    iput p0, p6, La92;->b:F

    iput p0, p6, La92;->c:F

    :goto_7
    iget p0, p6, La92;->b:F

    add-float/2addr p0, p5

    iput p0, p6, La92;->b:F

    iput-boolean v3, p6, La92;->a:Z

    iget p0, p4, LI82;->b:I

    int-to-float p0, p0

    iput p0, p6, La92;->d:F

    iget p0, p4, LI82;->c:I

    int-to-float p0, p0

    iput p0, p6, La92;->e:F

    return v0
.end method

.method public static m(Landroid/text/TextPaint;LT62;Landroid/content/Context;)V
    .locals 5

    iget v0, p1, LT62;->i:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    int-to-float v0, v0

    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    :cond_0
    iget v0, p1, LT62;->v:I

    if-ne v0, v1, :cond_1

    iget v2, p1, LT62;->w:I

    if-ne v2, v1, :cond_1

    iget-object v2, p1, LT62;->x:Ljava/lang/String;

    if-eqz v2, :cond_4

    :cond_1
    iget v2, p1, LT62;->w:I

    iget-object v3, p1, LT62;->x:Ljava/lang/String;

    invoke-virtual {p2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p2

    const-string v4, "getAssets(...)"

    invoke-static {p2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x0

    invoke-static {v4, v0, v2, v3, p2}, LFB1;->M(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget v0, p1, LT62;->v:I

    if-eq v0, v1, :cond_4

    invoke-virtual {p2}, Landroid/graphics/Typeface;->getStyle()I

    move-result v1

    if-eq v0, v1, :cond_4

    iget p1, p1, LT62;->v:I

    invoke-virtual {p2}, Landroid/graphics/Typeface;->getStyle()I

    move-result p2

    not-int p2, p2

    and-int/2addr p1, p2

    and-int/lit8 p2, p1, 0x1

    if-eqz p2, :cond_2

    const/4 p2, 0x1

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {p0, p2}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_3

    const/high16 p1, -0x41800000    # -0.25f

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :goto_1
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setTextSkewX(F)V

    :cond_4
    return-void
.end method
