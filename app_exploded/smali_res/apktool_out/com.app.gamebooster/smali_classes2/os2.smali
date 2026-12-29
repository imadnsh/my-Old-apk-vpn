.class public final Los2;
.super Landroid/widget/FrameLayout;
.source "SourceFile"

# interfaces
.implements Lb32;


# instance fields
.field public final a:Lxu;

.field public final b:Lms2;

.field public c:Ljava/util/List;

.field public d:Lyu;

.field public e:F

.field public f:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Los2;->c:Ljava/util/List;

    sget-object v1, Lyu;->g:Lyu;

    iput-object v1, p0, Los2;->d:Lyu;

    const v1, 0x3d5a511a    # 0.0533f

    iput v1, p0, Los2;->e:F

    const v1, 0x3da3d70a    # 0.08f

    iput v1, p0, Los2;->f:F

    new-instance v1, Lxu;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lxu;-><init>(Landroid/content/Context;I)V

    iput-object v1, p0, Los2;->a:Lxu;

    new-instance v3, Lms2;

    invoke-direct {v3, p1, v0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object v3, p0, Los2;->b:Lms2;

    invoke-virtual {v3, v2}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;Lyu;FF)V
    .locals 5

    iput-object p2, p0, Los2;->d:Lyu;

    iput p3, p0, Los2;->e:F

    iput p4, p0, Los2;->f:F

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/text/Cue;

    iget-object v4, v3, Landroidx/media3/common/text/Cue;->bitmap:Landroid/graphics/Bitmap;

    if-eqz v4, :cond_0

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Los2;->c:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_3

    :cond_2
    iput-object v1, p0, Los2;->c:Ljava/util/List;

    invoke-virtual {p0}, Los2;->c()V

    :cond_3
    iget-object p1, p0, Los2;->a:Lxu;

    invoke-virtual {p1, v0, p2, p3, p4}, Lxu;->a(Ljava/util/List;Lyu;FF)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final b(FI)Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-static {p2, v0, v1, p1}, Lc32;->b(IIIF)F

    move-result p1

    const p2, -0x800001

    cmpl-float p2, p1, p2

    if-nez p2, :cond_0

    const-string p1, "unset"

    return-object p1

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "%.2fpx"

    invoke-static {p2, p1}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final c()V
    .locals 43

    move-object/from16 v0, p0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, v0, Los2;->d:Lyu;

    iget v2, v2, Lyu;->a:I

    invoke-static {v2}, LU51;->L(I)Ljava/lang/String;

    move-result-object v2

    iget v3, v0, Los2;->e:F

    const/4 v4, 0x0

    invoke-virtual {v0, v3, v4}, Los2;->b(FI)Ljava/lang/String;

    move-result-object v3

    const v5, 0x3f99999a    # 1.2f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    iget-object v7, v0, Los2;->d:Lyu;

    iget v8, v7, Lyu;->d:I

    iget v7, v7, Lyu;->e:I

    const-string v9, "unset"

    const/4 v10, 0x3

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eq v8, v12, :cond_3

    if-eq v8, v11, :cond_2

    if-eq v8, v10, :cond_1

    const/4 v13, 0x4

    if-eq v8, v13, :cond_0

    move-object v7, v9

    goto :goto_0

    :cond_0
    invoke-static {v7}, LU51;->L(I)Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const-string v8, "-0.05em -0.05em 0.15em %s"

    invoke-static {v8, v7}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    goto :goto_0

    :cond_1
    invoke-static {v7}, LU51;->L(I)Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const-string v8, "0.06em 0.08em 0.15em %s"

    invoke-static {v8, v7}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    goto :goto_0

    :cond_2
    invoke-static {v7}, LU51;->L(I)Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const-string v8, "0.1em 0.12em 0.15em %s"

    invoke-static {v8, v7}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    goto :goto_0

    :cond_3
    invoke-static {v7}, LU51;->L(I)Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const-string v8, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s"

    invoke-static {v8, v7}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    :goto_0
    filled-new-array {v2, v3, v6, v7}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "<body><div style=\'-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;\'>"

    invoke-static {v3, v2}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iget-object v3, v0, Los2;->d:Lyu;

    iget v3, v3, Lyu;->b:I

    invoke-static {v3}, LU51;->L(I)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v6, "background-color:%s;"

    invoke-static {v6, v3}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v7, ".default_bg,.default_bg *"

    invoke-virtual {v2, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move v3, v4

    :goto_1
    iget-object v7, v0, Los2;->c:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    if-ge v3, v7, :cond_54

    iget-object v7, v0, Los2;->c:Ljava/util/List;

    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/media3/common/text/Cue;

    iget v8, v7, Landroidx/media3/common/text/Cue;->position:F

    const v13, -0x800001

    cmpl-float v14, v8, v13

    const/high16 v15, 0x42c80000    # 100.0f

    if-eqz v14, :cond_4

    mul-float/2addr v8, v15

    goto :goto_2

    :cond_4
    const/high16 v8, 0x42480000    # 50.0f

    :goto_2
    iget v14, v7, Landroidx/media3/common/text/Cue;->positionAnchor:I

    const/16 v16, -0x32

    const/16 v17, -0x64

    if-eq v14, v12, :cond_6

    if-eq v14, v11, :cond_5

    move v14, v4

    move/from16 v18, v5

    goto :goto_3

    :cond_5
    move/from16 v18, v5

    move/from16 v14, v17

    goto :goto_3

    :cond_6
    move/from16 v18, v5

    move/from16 v14, v16

    :goto_3
    iget v5, v7, Landroidx/media3/common/text/Cue;->line:F

    cmpl-float v19, v5, v13

    const/high16 v20, 0x3f800000    # 1.0f

    const/16 v21, 0x0

    move/from16 v22, v13

    const-string v13, "%.2f%%"

    if-eqz v19, :cond_e

    move/from16 v19, v15

    iget v15, v7, Landroidx/media3/common/text/Cue;->lineType:I

    if-eq v15, v12, :cond_c

    mul-float v5, v5, v19

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v13, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    iget v15, v7, Landroidx/media3/common/text/Cue;->verticalType:I

    if-ne v15, v12, :cond_9

    iget v15, v7, Landroidx/media3/common/text/Cue;->lineAnchor:I

    if-eq v15, v12, :cond_8

    if-eq v15, v11, :cond_7

    move v15, v4

    goto :goto_4

    :cond_7
    move/from16 v15, v17

    goto :goto_4

    :cond_8
    move/from16 v15, v16

    :goto_4
    neg-int v15, v15

    move/from16 v17, v15

    goto :goto_6

    :cond_9
    iget v15, v7, Landroidx/media3/common/text/Cue;->lineAnchor:I

    if-eq v15, v12, :cond_b

    if-eq v15, v11, :cond_a

    move/from16 v16, v4

    goto :goto_5

    :cond_a
    move/from16 v16, v17

    :cond_b
    :goto_5
    move/from16 v17, v16

    :goto_6
    move-object/from16 v27, v5

    move v5, v4

    goto :goto_7

    :cond_c
    cmpl-float v15, v5, v21

    const-string v10, "%.2fem"

    if-ltz v15, :cond_d

    mul-float v5, v5, v18

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v10, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    move/from16 v17, v4

    move-object/from16 v27, v5

    move/from16 v5, v17

    goto :goto_7

    :cond_d
    neg-float v5, v5

    sub-float v5, v5, v20

    mul-float v5, v5, v18

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v10, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    move/from16 v17, v4

    move-object/from16 v27, v5

    move v5, v12

    goto :goto_7

    :cond_e
    move/from16 v19, v15

    iget v5, v0, Los2;->f:F

    sub-float v20, v20, v5

    mul-float v20, v20, v19

    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v13, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    goto :goto_6

    :goto_7
    iget v10, v7, Landroidx/media3/common/text/Cue;->size:F

    cmpl-float v15, v10, v22

    if-eqz v15, :cond_f

    mul-float v10, v10, v19

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-static {v13, v10}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    :goto_8
    move-object/from16 v29, v10

    goto :goto_9

    :cond_f
    const-string v10, "fit-content"

    goto :goto_8

    :goto_9
    iget-object v10, v7, Landroidx/media3/common/text/Cue;->textAlignment:Landroid/text/Layout$Alignment;

    const-string v13, "start"

    const-string v15, "end"

    const-string v20, "center"

    if-nez v10, :cond_10

    :goto_a
    move-object/from16 v30, v20

    goto :goto_b

    :cond_10
    sget-object v22, Lns2;->a:[I

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    aget v10, v22, v10

    if-eq v10, v12, :cond_12

    if-eq v10, v11, :cond_11

    goto :goto_a

    :cond_11
    move-object/from16 v30, v15

    goto :goto_b

    :cond_12
    move-object/from16 v30, v13

    :goto_b
    iget v10, v7, Landroidx/media3/common/text/Cue;->verticalType:I

    if-eq v10, v12, :cond_14

    if-eq v10, v11, :cond_13

    const-string v10, "horizontal-tb"

    :goto_c
    move-object/from16 v31, v10

    goto :goto_d

    :cond_13
    const-string v10, "vertical-lr"

    goto :goto_c

    :cond_14
    const-string v10, "vertical-rl"

    goto :goto_c

    :goto_d
    iget v10, v7, Landroidx/media3/common/text/Cue;->textSizeType:I

    iget v4, v7, Landroidx/media3/common/text/Cue;->textSize:F

    invoke-virtual {v0, v4, v10}, Los2;->b(FI)Ljava/lang/String;

    move-result-object v32

    iget-boolean v4, v7, Landroidx/media3/common/text/Cue;->windowColorSet:Z

    if-eqz v4, :cond_15

    iget v4, v7, Landroidx/media3/common/text/Cue;->windowColor:I

    goto :goto_e

    :cond_15
    iget-object v4, v0, Los2;->d:Lyu;

    iget v4, v4, Lyu;->c:I

    :goto_e
    invoke-static {v4}, LU51;->L(I)Ljava/lang/String;

    move-result-object v33

    iget v4, v7, Landroidx/media3/common/text/Cue;->verticalType:I

    const-string v10, "right"

    const-string v23, "top"

    const-string v24, "left"

    if-eq v4, v12, :cond_1a

    if-eq v4, v11, :cond_17

    if-eqz v5, :cond_16

    const-string v23, "bottom"

    :cond_16
    move-object/from16 v26, v23

    goto :goto_11

    :cond_17
    if-eqz v5, :cond_18

    goto :goto_10

    :cond_18
    :goto_f
    move-object/from16 v10, v24

    :cond_19
    :goto_10
    move-object/from16 v26, v10

    move-object/from16 v24, v23

    goto :goto_11

    :cond_1a
    if-eqz v5, :cond_19

    goto :goto_f

    :goto_11
    if-eq v4, v11, :cond_1c

    if-ne v4, v12, :cond_1b

    goto :goto_13

    :cond_1b
    const-string v4, "width"

    :goto_12
    move-object/from16 v28, v4

    goto :goto_14

    :cond_1c
    :goto_13
    const-string v4, "height"

    move/from16 v28, v17

    move/from16 v17, v14

    move/from16 v14, v28

    goto :goto_12

    :goto_14
    iget-object v4, v7, Landroidx/media3/common/text/Cue;->text:Ljava/lang/CharSequence;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->density:F

    sget-object v10, LVX1;->a:Ljava/util/regex/Pattern;

    const-string v10, "</span>"

    const-string v12, ""

    if-nez v4, :cond_1d

    new-instance v4, LyE;

    invoke-direct {v4, v12, v11}, LyE;-><init>(Ljava/lang/String;I)V

    move/from16 v37, v3

    :goto_15
    move-object/from16 v39, v6

    move/from16 v25, v8

    move-object/from16 v36, v12

    move-object/from16 v42, v13

    goto/16 :goto_27

    :cond_1d
    instance-of v11, v4, Landroid/text/Spanned;

    if-nez v11, :cond_1e

    new-instance v5, LyE;

    invoke-static {v4}, LVX1;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v4

    const/4 v11, 0x2

    invoke-direct {v5, v4, v11}, LyE;-><init>(Ljava/lang/String;I)V

    move/from16 v37, v3

    move-object v4, v5

    goto :goto_15

    :cond_1e
    check-cast v4, Landroid/text/Spanned;

    new-instance v11, Ljava/util/HashSet;

    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    move/from16 v37, v3

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v3

    move/from16 v23, v5

    const-class v5, Landroid/text/style/BackgroundColorSpan;

    move/from16 v25, v8

    const/4 v8, 0x0

    invoke-interface {v4, v8, v3, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Landroid/text/style/BackgroundColorSpan;

    array-length v5, v3

    const/4 v8, 0x0

    :goto_16
    if-ge v8, v5, :cond_1f

    aget-object v34, v3, v8

    invoke-virtual/range {v34 .. v34}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    move-result v34

    move-object/from16 v35, v3

    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v11, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v3, v35

    goto :goto_16

    :cond_1f
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v11}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_17
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_20

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    const-string v11, "bg_"

    invoke-static {v8, v11}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v11

    move-object/from16 v34, v5

    const-string v5, ",."

    move/from16 v35, v8

    const-string v8, " *"

    move-object/from16 v36, v12

    const-string v12, "."

    invoke-static {v12, v11, v5, v11, v8}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static/range {v35 .. v35}, LU51;->L(I)Ljava/lang/String;

    move-result-object v8

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6, v8}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v5, v34

    move-object/from16 v12, v36

    goto :goto_17

    :cond_20
    move-object/from16 v36, v12

    new-instance v3, Landroid/util/SparseArray;

    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v5

    const-class v8, Ljava/lang/Object;

    const/4 v11, 0x0

    invoke-interface {v4, v11, v5, v8}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v5

    array-length v8, v5

    const/4 v11, 0x0

    :goto_18
    if-ge v11, v8, :cond_47

    aget-object v12, v5, v11

    move-object/from16 v34, v5

    instance-of v5, v12, Landroid/text/style/StrikethroughSpan;

    const/16 v35, 0x0

    if-eqz v5, :cond_21

    const-string v38, "<span style=\'text-decoration:line-through;\'>"

    move-object/from16 v39, v38

    move/from16 v38, v5

    move-object/from16 v5, v39

    move-object/from16 v39, v6

    :goto_19
    move/from16 v40, v8

    move/from16 v41, v11

    move-object/from16 v42, v13

    goto/16 :goto_1f

    :cond_21
    move/from16 v38, v5

    instance-of v5, v12, Landroid/text/style/ForegroundColorSpan;

    if-eqz v5, :cond_22

    move-object v5, v12

    check-cast v5, Landroid/text/style/ForegroundColorSpan;

    invoke-virtual {v5}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    move-result v5

    invoke-static {v5}, LU51;->L(I)Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v39, v6

    const-string v6, "<span style=\'color:%s;\'>"

    invoke-static {v6, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    goto :goto_19

    :cond_22
    move-object/from16 v39, v6

    instance-of v5, v12, Landroid/text/style/BackgroundColorSpan;

    if-eqz v5, :cond_23

    move-object v5, v12

    check-cast v5, Landroid/text/style/BackgroundColorSpan;

    invoke-virtual {v5}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "<span class=\'bg_%s\'>"

    invoke-static {v6, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    goto :goto_19

    :cond_23
    instance-of v5, v12, Landroidx/media3/common/text/HorizontalTextInVerticalContextSpan;

    if-eqz v5, :cond_24

    const-string v5, "<span style=\'text-combine-upright:all;\'>"

    goto :goto_19

    :cond_24
    instance-of v5, v12, Landroid/text/style/AbsoluteSizeSpan;

    if-eqz v5, :cond_26

    move-object v5, v12

    check-cast v5, Landroid/text/style/AbsoluteSizeSpan;

    invoke-virtual {v5}, Landroid/text/style/AbsoluteSizeSpan;->getDip()Z

    move-result v6

    if-eqz v6, :cond_25

    invoke-virtual {v5}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v5

    int-to-float v5, v5

    goto :goto_1a

    :cond_25
    invoke-virtual {v5}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v5

    int-to-float v5, v5

    div-float v5, v5, v23

    :goto_1a
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "<span style=\'font-size:%.2fpx;\'>"

    invoke-static {v6, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    goto :goto_19

    :cond_26
    instance-of v5, v12, Landroid/text/style/RelativeSizeSpan;

    if-eqz v5, :cond_27

    move-object v5, v12

    check-cast v5, Landroid/text/style/RelativeSizeSpan;

    invoke-virtual {v5}, Landroid/text/style/RelativeSizeSpan;->getSizeChange()F

    move-result v5

    mul-float v5, v5, v19

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "<span style=\'font-size:%.2f%%;\'>"

    invoke-static {v6, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_19

    :cond_27
    instance-of v5, v12, Landroid/text/style/TypefaceSpan;

    if-eqz v5, :cond_29

    move-object v5, v12

    check-cast v5, Landroid/text/style/TypefaceSpan;

    invoke-virtual {v5}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_28

    const-string v6, "<span style=\'font-family:\"%s\";\'>"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_19

    :cond_28
    :goto_1b
    move/from16 v40, v8

    move/from16 v41, v11

    move-object/from16 v42, v13

    move-object/from16 v5, v35

    goto/16 :goto_1f

    :cond_29
    instance-of v5, v12, Landroid/text/style/StyleSpan;

    if-eqz v5, :cond_2d

    move-object v5, v12

    check-cast v5, Landroid/text/style/StyleSpan;

    invoke-virtual {v5}, Landroid/text/style/StyleSpan;->getStyle()I

    move-result v5

    const/4 v6, 0x1

    if-eq v5, v6, :cond_2c

    const/4 v6, 0x2

    if-eq v5, v6, :cond_2b

    const/4 v6, 0x3

    if-eq v5, v6, :cond_2a

    goto :goto_1b

    :cond_2a
    const-string v5, "<b><i>"

    goto/16 :goto_19

    :cond_2b
    const-string v5, "<i>"

    goto/16 :goto_19

    :cond_2c
    const-string v5, "<b>"

    goto/16 :goto_19

    :cond_2d
    instance-of v5, v12, Landroidx/media3/common/text/RubySpan;

    if-eqz v5, :cond_31

    move-object v5, v12

    check-cast v5, Landroidx/media3/common/text/RubySpan;

    iget v5, v5, Landroidx/media3/common/text/RubySpan;->position:I

    const/4 v6, -0x1

    if-eq v5, v6, :cond_30

    const/4 v6, 0x1

    if-eq v5, v6, :cond_2f

    const/4 v6, 0x2

    if-eq v5, v6, :cond_2e

    goto :goto_1b

    :cond_2e
    const-string v5, "<ruby style=\'ruby-position:under;\'>"

    goto/16 :goto_19

    :cond_2f
    const-string v5, "<ruby style=\'ruby-position:over;\'>"

    goto/16 :goto_19

    :cond_30
    const-string v5, "<ruby style=\'ruby-position:unset;\'>"

    goto/16 :goto_19

    :cond_31
    instance-of v5, v12, Landroid/text/style/UnderlineSpan;

    if-eqz v5, :cond_32

    const-string v5, "<u>"

    goto/16 :goto_19

    :cond_32
    instance-of v5, v12, Landroidx/media3/common/text/TextEmphasisSpan;

    if-eqz v5, :cond_28

    move-object v5, v12

    check-cast v5, Landroidx/media3/common/text/TextEmphasisSpan;

    iget v6, v5, Landroidx/media3/common/text/TextEmphasisSpan;->markShape:I

    move/from16 v40, v8

    iget v8, v5, Landroidx/media3/common/text/TextEmphasisSpan;->markFill:I

    move/from16 v41, v11

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v42, v13

    const/4 v13, 0x1

    if-eq v8, v13, :cond_34

    const/4 v13, 0x2

    if-eq v8, v13, :cond_33

    goto :goto_1c

    :cond_33
    const-string v8, "open "

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1c

    :cond_34
    const/4 v13, 0x2

    const-string v8, "filled "

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1c
    if-eqz v6, :cond_38

    const/4 v8, 0x1

    if-eq v6, v8, :cond_37

    if-eq v6, v13, :cond_36

    const/4 v8, 0x3

    if-eq v6, v8, :cond_35

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1d

    :cond_35
    const-string v6, "sesame"

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1d

    :cond_36
    const-string v6, "dot"

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1d

    :cond_37
    const-string v6, "circle"

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1d

    :cond_38
    const-string v6, "none"

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1d
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    iget v5, v5, Landroidx/media3/common/text/TextEmphasisSpan;->position:I

    const/4 v11, 0x2

    if-eq v5, v11, :cond_39

    const-string v5, "over right"

    goto :goto_1e

    :cond_39
    const-string v5, "under left"

    :goto_1e
    const-string v8, "<span style=\'-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;\'>"

    filled-new-array {v6, v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v8, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :goto_1f
    if-nez v38, :cond_3a

    instance-of v6, v12, Landroid/text/style/ForegroundColorSpan;

    if-nez v6, :cond_3a

    instance-of v6, v12, Landroid/text/style/BackgroundColorSpan;

    if-nez v6, :cond_3a

    instance-of v6, v12, Landroidx/media3/common/text/HorizontalTextInVerticalContextSpan;

    if-nez v6, :cond_3a

    instance-of v6, v12, Landroid/text/style/AbsoluteSizeSpan;

    if-nez v6, :cond_3a

    instance-of v6, v12, Landroid/text/style/RelativeSizeSpan;

    if-nez v6, :cond_3a

    instance-of v6, v12, Landroidx/media3/common/text/TextEmphasisSpan;

    if-eqz v6, :cond_3b

    :cond_3a
    const/4 v8, 0x3

    goto :goto_22

    :cond_3b
    instance-of v6, v12, Landroid/text/style/TypefaceSpan;

    if-eqz v6, :cond_3d

    move-object v6, v12

    check-cast v6, Landroid/text/style/TypefaceSpan;

    invoke-virtual {v6}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_3c

    move-object v6, v10

    :goto_20
    const/4 v8, 0x3

    goto :goto_23

    :cond_3c
    move-object/from16 v6, v35

    goto :goto_20

    :cond_3d
    instance-of v6, v12, Landroid/text/style/StyleSpan;

    if-eqz v6, :cond_42

    move-object v6, v12

    check-cast v6, Landroid/text/style/StyleSpan;

    invoke-virtual {v6}, Landroid/text/style/StyleSpan;->getStyle()I

    move-result v6

    const/4 v8, 0x1

    if-eq v6, v8, :cond_41

    const/4 v11, 0x2

    if-eq v6, v11, :cond_40

    const/4 v8, 0x3

    if-eq v6, v8, :cond_3e

    goto :goto_21

    :cond_3e
    const-string v35, "</i></b>"

    :cond_3f
    :goto_21
    move-object/from16 v6, v35

    goto :goto_23

    :cond_40
    const/4 v8, 0x3

    const-string v35, "</i>"

    goto :goto_21

    :cond_41
    const/4 v8, 0x3

    const-string v35, "</b>"

    goto :goto_21

    :cond_42
    const/4 v8, 0x3

    instance-of v6, v12, Landroidx/media3/common/text/RubySpan;

    if-eqz v6, :cond_43

    move-object v6, v12

    check-cast v6, Landroidx/media3/common/text/RubySpan;

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v13, "<rt>"

    invoke-direct {v11, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, v6, Landroidx/media3/common/text/RubySpan;->rubyText:Ljava/lang/String;

    invoke-static {v6}, LVX1;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "</rt></ruby>"

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v35

    goto :goto_21

    :cond_43
    instance-of v6, v12, Landroid/text/style/UnderlineSpan;

    if-eqz v6, :cond_3f

    const-string v35, "</u>"

    goto :goto_21

    :goto_22
    move-object v6, v10

    :goto_23
    invoke-interface {v4, v12}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v11

    invoke-interface {v4, v12}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v12

    if-eqz v5, :cond_46

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v13, LTX1;

    invoke-direct {v13, v11, v5, v12, v6}, LTX1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-virtual {v3, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUX1;

    if-nez v5, :cond_44

    new-instance v5, LUX1;

    invoke-direct {v5}, LUX1;-><init>()V

    invoke-virtual {v3, v11, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_44
    iget-object v5, v5, LUX1;->a:Ljava/util/ArrayList;

    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUX1;

    if-nez v5, :cond_45

    new-instance v5, LUX1;

    invoke-direct {v5}, LUX1;-><init>()V

    invoke-virtual {v3, v12, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_45
    iget-object v5, v5, LUX1;->b:Ljava/util/ArrayList;

    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_46
    add-int/lit8 v11, v41, 0x1

    move-object/from16 v5, v34

    move-object/from16 v6, v39

    move/from16 v8, v40

    move-object/from16 v13, v42

    goto/16 :goto_18

    :cond_47
    move-object/from16 v39, v6

    move-object/from16 v42, v13

    const/4 v8, 0x3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v6, 0x0

    const/4 v11, 0x0

    :goto_24
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    move-result v12

    if-ge v6, v12, :cond_4a

    invoke-virtual {v3, v6}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v12

    invoke-interface {v4, v11, v12}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v11

    invoke-static {v11}, LVX1;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LUX1;

    iget-object v13, v11, LUX1;->b:Ljava/util/ArrayList;

    iget-object v8, v11, LUX1;->a:Ljava/util/ArrayList;

    move-object/from16 v19, v3

    sget-object v3, LTX1;->f:Lza;

    invoke-static {v13, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object v3, v11, LUX1;->b:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_25
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_48

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LTX1;

    iget-object v11, v11, LTX1;->d:Ljava/lang/String;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_25

    :cond_48
    sget-object v3, LTX1;->e:Lza;

    invoke-static {v8, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_26
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_49

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LTX1;

    iget-object v8, v8, LTX1;->c:Ljava/lang/String;

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_26

    :cond_49
    add-int/lit8 v6, v6, 0x1

    move v11, v12

    move-object/from16 v3, v19

    const/4 v8, 0x3

    goto :goto_24

    :cond_4a
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v3

    invoke-interface {v4, v11, v3}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-static {v3}, LVX1;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v4, LyE;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v11, 0x2

    invoke-direct {v4, v3, v11}, LyE;-><init>(Ljava/lang/String;I)V

    :goto_27
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_28
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_4c

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4b

    goto :goto_29

    :cond_4b
    const/4 v5, 0x0

    goto :goto_2a

    :cond_4c
    :goto_29
    const/4 v5, 0x1

    :goto_2a
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    goto :goto_28

    :cond_4d
    invoke-static/range {v37 .. v37}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v23

    invoke-static/range {v25 .. v25}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v25

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v34

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v35

    iget v3, v7, Landroidx/media3/common/text/Cue;->shearDegrees:F

    cmpl-float v5, v3, v21

    if-eqz v5, :cond_50

    iget v5, v7, Landroidx/media3/common/text/Cue;->verticalType:I

    const/4 v11, 0x2

    if-eq v5, v11, :cond_4f

    const/4 v6, 0x1

    if-ne v5, v6, :cond_4e

    goto :goto_2b

    :cond_4e
    const-string v5, "skewX"

    goto :goto_2c

    :cond_4f
    :goto_2b
    const-string v5, "skewY"

    :goto_2c
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v5, v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v5, "%s(%.2fdeg)"

    invoke-static {v5, v3}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v36, v12

    :cond_50
    filled-new-array/range {v23 .. v36}, [Ljava/lang/Object;

    move-result-object v3

    const-string v5, "<div style=\'position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;\'>"

    invoke-static {v5, v3}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "<span class=\'%s\'>"

    const-string v5, "default_bg"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3, v5}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v7, Landroidx/media3/common/text/Cue;->multiRowAlignment:Landroid/text/Layout$Alignment;

    iget-object v4, v4, LyE;->b:Ljava/lang/String;

    if-eqz v3, :cond_53

    sget-object v5, Lns2;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v5, v3

    const/4 v6, 0x1

    if-eq v3, v6, :cond_52

    const/4 v11, 0x2

    if-eq v3, v11, :cond_51

    move-object/from16 v13, v20

    goto :goto_2d

    :cond_51
    move-object v13, v15

    goto :goto_2d

    :cond_52
    const/4 v11, 0x2

    move-object/from16 v13, v42

    :goto_2d
    filled-new-array {v13}, [Ljava/lang/Object;

    move-result-object v3

    const-string v5, "<span style=\'display:inline-block; text-align:%s;\'>"

    invoke-static {v5, v3}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2e

    :cond_53
    const/4 v11, 0x2

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_2e
    const-string v3, "</span></div>"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v37, 0x1

    move/from16 v5, v18

    move-object/from16 v6, v39

    const/4 v4, 0x0

    const/4 v10, 0x3

    const/4 v12, 0x1

    goto/16 :goto_1

    :cond_54
    const-string v3, "</div></body></html>"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "<html><head><style>"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_55

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "{"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "}"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2f

    :cond_55
    const-string v2, "</style></head>"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v8, 0x0

    invoke-virtual {v1, v8, v2}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lgw;->c:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    const/4 v6, 0x1

    invoke-static {v1, v6}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v1

    const-string v2, "text/html"

    const-string v3, "base64"

    iget-object v4, v0, Los2;->b:Lms2;

    invoke-virtual {v4, v1, v2, v3}, Landroid/webkit/WebView;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    move p2, p1

    move-object p1, p0

    if-eqz p2, :cond_0

    iget-object p2, p1, Los2;->c:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_0

    invoke-virtual {p0}, Los2;->c()V

    :cond_0
    return-void
.end method
