.class public final Lw01;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final a:Landroid/graphics/Paint;

.field public final b:[F

.field public final c:[I

.field public final d:F

.field public final e:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v0, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v0, v2}, Landroid/graphics/Paint;-><init>(I)V

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iput-object v0, p0, Lw01;->a:Landroid/graphics/Paint;

    const/4 v0, 0x6

    new-array v2, v0, [F

    move v3, v1

    :goto_0
    if-ge v3, v0, :cond_0

    const v4, 0x3ecccccd    # 0.4f

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iput-object v2, p0, Lw01;->b:[F

    new-array v2, v0, [I

    :goto_1
    if-ge v1, v0, :cond_1

    const v3, 0x7f0604ab

    invoke-virtual {p1, v3}, Landroid/content/Context;->getColor(I)I

    move-result v3

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    iput-object v2, p0, Lw01;->c:[I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x40c00000    # 6.0f

    mul-float/2addr p1, v0

    iput p1, p0, Lw01;->d:F

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x40400000    # 3.0f

    mul-float/2addr p1, v0

    iput p1, p0, Lw01;->e:F

    return-void
.end method


# virtual methods
.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 14

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v6, v1

    iget-object v1, p0, Lw01;->b:[F

    array-length v2, v1

    add-int/lit8 v2, v2, -0x1

    int-to-float v2, v2

    iget v10, p0, Lw01;->e:F

    mul-float/2addr v2, v10

    sub-float/2addr v0, v2

    array-length v2, v1

    int-to-float v2, v2

    div-float/2addr v0, v2

    const/high16 v2, 0x3f800000    # 1.0f

    cmpg-float v3, v0, v2

    if-gez v3, :cond_0

    move v0, v2

    :cond_0
    iget v2, p0, Lw01;->d:F

    const/high16 v11, 0x40000000    # 2.0f

    div-float v3, v0, v11

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v7

    array-length v12, v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v13, v3

    move v3, v2

    :goto_0
    if-ge v13, v12, :cond_2

    aget v2, v1, v13

    mul-float/2addr v2, v6

    cmpg-float v4, v2, v11

    if-gez v4, :cond_1

    move v2, v11

    :cond_1
    sub-float v4, v6, v2

    iget-object v2, p0, Lw01;->c:[I

    aget v2, v2, v13

    iget-object v9, p0, Lw01;->a:Landroid/graphics/Paint;

    invoke-virtual {v9, v2}, Landroid/graphics/Paint;->setColor(I)V

    add-float v5, v3, v0

    move v8, v7

    move-object v2, p1

    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    add-float p1, v0, v10

    add-float/2addr v3, p1

    add-int/lit8 v13, v13, 0x1

    move-object p1, v2

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final setHealthStates(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LvD;",
            ">;)V"
        }
    .end annotation

    const-string v0, "states"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    const/4 v0, 0x6

    invoke-static {p1, v0}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p1

    iget-object v0, p0, Lw01;->b:[F

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_6

    invoke-static {v2, p1}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvD;

    if-nez v3, :cond_0

    sget-object v3, LvD;->c:LvD;

    :cond_0
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    iget-object v4, p0, Lw01;->c:[I

    if-eqz v3, :cond_5

    const/4 v5, 0x1

    if-eq v3, v5, :cond_4

    const/4 v5, 0x2

    if-eq v3, v5, :cond_3

    const/4 v5, 0x3

    const v6, 0x7f0600ea

    if-eq v3, v5, :cond_2

    const/4 v5, 0x4

    if-ne v3, v5, :cond_1

    const v3, 0x3f733333    # 0.95f

    aput v3, v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3, v6}, Landroid/content/Context;->getColor(I)I

    move-result v3

    aput v3, v4, v2

    goto :goto_1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    const/high16 v3, 0x3f400000    # 0.75f

    aput v3, v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3, v6}, Landroid/content/Context;->getColor(I)I

    move-result v3

    aput v3, v4, v2

    goto :goto_1

    :cond_3
    const v3, 0x3f0ccccd    # 0.55f

    aput v3, v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const v5, 0x7f0604ab

    invoke-virtual {v3, v5}, Landroid/content/Context;->getColor(I)I

    move-result v3

    aput v3, v4, v2

    goto :goto_1

    :cond_4
    const v3, 0x3eb33333    # 0.35f

    aput v3, v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const v5, 0x7f060469

    invoke-virtual {v3, v5}, Landroid/content/Context;->getColor(I)I

    move-result v3

    aput v3, v4, v2

    goto :goto_1

    :cond_5
    const v3, 0x3e3851ec    # 0.18f

    aput v3, v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const v5, 0x7f0600ed

    invoke-virtual {v3, v5}, Landroid/content/Context;->getColor(I)I

    move-result v3

    aput v3, v4, v2

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method
