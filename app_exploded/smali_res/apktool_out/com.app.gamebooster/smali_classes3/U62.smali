.class public final LU62;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:LJ92;

.field public g:F


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LU62;->a:Z

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, LU62;->b:F

    iput v0, p0, LU62;->c:F

    iput v0, p0, LU62;->d:F

    iput v0, p0, LU62;->e:F

    sget-object v1, LJ92;->f:LJ92;

    iput-object v1, p0, LU62;->f:LJ92;

    iput v0, p0, LU62;->g:F

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget v0, p0, LU62;->b:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, LU62;->b:F

    goto :goto_0

    :cond_0
    const/high16 v0, 0x41600000    # 14.0f

    :goto_0
    iget-boolean v1, p0, LU62;->a:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LU62;->d()F

    move-result v1

    invoke-static {v0, v1}, Lth0;->Y(FF)F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    :goto_1
    double-to-int v0, v0

    return v0

    :cond_1
    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    goto :goto_1
.end method

.method public final b()F
    .locals 2

    iget v0, p0, LU62;->d:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    return v0

    :cond_0
    iget-boolean v0, p0, LU62;->a:Z

    if-eqz v0, :cond_1

    iget v0, p0, LU62;->d:F

    invoke-virtual {p0}, LU62;->d()F

    move-result v1

    invoke-static {v0, v1}, Lth0;->Y(FF)F

    move-result v0

    goto :goto_0

    :cond_1
    iget v0, p0, LU62;->d:F

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    :goto_0
    invoke-virtual {p0}, LU62;->a()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    return v0
.end method

.method public final c()F
    .locals 3

    iget v0, p0, LU62;->c:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    return v0

    :cond_0
    iget-boolean v0, p0, LU62;->a:Z

    if-eqz v0, :cond_1

    iget v0, p0, LU62;->c:F

    invoke-virtual {p0}, LU62;->d()F

    move-result v1

    invoke-static {v0, v1}, Lth0;->Y(FF)F

    move-result v0

    goto :goto_0

    :cond_1
    iget v0, p0, LU62;->c:F

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    :goto_0
    iget v1, p0, LU62;->e:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_2

    iget v1, p0, LU62;->e:F

    cmpl-float v2, v1, v0

    if-lez v2, :cond_2

    return v1

    :cond_2
    return v0
.end method

.method public final d()F
    .locals 1

    iget v0, p0, LU62;->g:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, LU62;->g:F

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final e(F)V
    .locals 1

    const/4 v0, 0x0

    cmpg-float v0, p1, v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v0, p1, v0

    if-gez v0, :cond_1

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    const-string p1, "ReactNative"

    const-string v0, "maxFontSizeMultiplier must be NaN, 0, or >= 1"

    invoke-static {p1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/high16 p1, 0x7fc00000    # Float.NaN

    iput p1, p0, LU62;->g:F

    return-void

    :cond_1
    :goto_0
    iput p1, p0, LU62;->g:F

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 13

    iget-boolean v0, p0, LU62;->a:Z

    iget v1, p0, LU62;->b:F

    invoke-virtual {p0}, LU62;->a()I

    move-result v2

    iget v3, p0, LU62;->e:F

    iget v4, p0, LU62;->d:F

    invoke-virtual {p0}, LU62;->b()F

    move-result v5

    iget v6, p0, LU62;->c:F

    invoke-virtual {p0}, LU62;->c()F

    move-result v7

    iget-object v8, p0, LU62;->f:LJ92;

    iget v9, p0, LU62;->g:F

    invoke-virtual {p0}, LU62;->d()F

    move-result v10

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "\n    TextAttributes {\n      getAllowFontScaling(): "

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, "\n      getFontSize(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getEffectiveFontSize(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "\n      getHeightOfTallestInlineViewOrImage(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getLetterSpacing(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getEffectiveLetterSpacing(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getLineHeight(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getEffectiveLineHeight(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getTextTransform(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "\n      getMaxFontSizeMultiplier(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n      getEffectiveMaxFontSizeMultiplier(): "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "\n    }\n  "

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
