.class public Lcom/qmdeve/blurview/TabView;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mContext:Landroid/content/Context;

.field private mIcon:Landroid/graphics/drawable/Drawable;

.field private mIconSize:F

.field private mIndex:I

.field private mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

.field private final mTextBounds:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;IF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    iput-object p2, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    iput p3, p0, Lcom/qmdeve/blurview/TabView;->mIndex:I

    iput p4, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p2}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getIcon()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getIcon()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p2}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getIcon()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/TabView;->loadIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    :cond_0
    iget-object p1, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-nez p1, :cond_1

    invoke-direct {p0}, Lcom/qmdeve/blurview/TabView;->createPlaceholderIcon()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    :cond_1
    return-void
.end method

.method private calculateContentHeight(IZZF)I
    .locals 1

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    if-eqz p3, :cond_0

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    invoke-virtual {p1, p4}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p2}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p3}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p3

    iget-object p4, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget p1, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    move-result p2

    int-to-float p2, p2

    add-float/2addr p1, p2

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const/high16 p3, 0x40800000    # 4.0f

    invoke-static {p2, p3}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p2

    add-float/2addr p2, p1

    float-to-int p1, p2

    return p1

    :cond_0
    if-eqz p2, :cond_1

    iget p1, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    float-to-int p1, p1

    return p1

    :cond_1
    if-eqz p3, :cond_2

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    invoke-virtual {p1, p4}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p2}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p3}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p3

    iget-object p4, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result p1

    :cond_2
    return p1
.end method

.method private createPlaceholderIcon()Landroid/graphics/drawable/Drawable;
    .locals 4

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    const v1, -0x333334

    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    iget v1, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    float-to-int v2, v1

    float-to-int v1, v1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v3, v2, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    return-object v0
.end method

.method private drawIconAndText(Landroid/graphics/Canvas;IIIIIFZ)V
    .locals 3

    iget p5, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    float-to-int v0, p5

    const/4 v1, 0x2

    invoke-static {p4, v0, v1, p2}, LLz;->d(IIII)I

    move-result v0

    iget-object v1, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_0

    float-to-int v2, p5

    add-int/2addr v2, v0

    float-to-int p5, p5

    add-int/2addr p5, p3

    invoke-virtual {v1, v0, p3, v2, p5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object p5, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    iget-object p5, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {p5, p6, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    iget-object p5, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p5, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    iget-object p5, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p5}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    :cond_0
    new-instance p5, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p5, v0}, Landroid/graphics/Paint;-><init>(I)V

    invoke-virtual {p5, p6}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p5, p7}, Landroid/graphics/Paint;->setTextSize(F)V

    if-eqz p8, :cond_1

    sget-object p6, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    goto :goto_0

    :cond_1
    sget-object p6, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    :goto_0
    invoke-virtual {p5, p6}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    sget-object p6, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {p5, p6}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object p6, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p6}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p6

    iget-object p7, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p7}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p7

    invoke-virtual {p7}, Ljava/lang/String;->length()I

    move-result p7

    iget-object p8, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    const/4 v1, 0x0

    invoke-virtual {p5, p6, v1, p7, p8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    int-to-float p2, p2

    int-to-float p4, p4

    const/high16 p6, 0x40000000    # 2.0f

    div-float/2addr p4, p6

    add-float/2addr p4, p2

    iget p2, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    float-to-int p2, p2

    add-int/2addr p3, p2

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    move-result p2

    add-int/2addr p2, p3

    int-to-float p2, p2

    iget-object p3, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    const/high16 p6, 0x40800000    # 4.0f

    invoke-static {v0, p6, p3}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p3

    add-float/2addr p3, p2

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p2}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, p4, p3, p5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void
.end method

.method private drawIconOnly(Landroid/graphics/Canvas;IIIII)V
    .locals 3

    iget v0, p0, Lcom/qmdeve/blurview/TabView;->mIconSize:F

    float-to-int v1, v0

    const/4 v2, 0x2

    invoke-static {p4, v1, v2, p2}, LLz;->d(IIII)I

    move-result p2

    float-to-int p4, v0

    invoke-static {p5, p4, v2, p3}, LLz;->d(IIII)I

    move-result p3

    iget-object p4, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz p4, :cond_0

    float-to-int p5, v0

    add-int/2addr p5, p2

    float-to-int v0, v0

    add-int/2addr v0, p3

    invoke-virtual {p4, p2, p3, p5, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    sget-object p3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {p2, p6, p3}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    :cond_0
    return-void
.end method

.method private drawTextOnly(Landroid/graphics/Canvas;IIIIIFZ)V
    .locals 2

    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    invoke-virtual {v0, p6}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {v0, p7}, Landroid/graphics/Paint;->setTextSize(F)V

    if-eqz p8, :cond_0

    sget-object p6, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    goto :goto_0

    :cond_0
    sget-object p6, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    :goto_0
    invoke-virtual {v0, p6}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    sget-object p6, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v0, p6}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object p6, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p6}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p6

    iget-object p7, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p7}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p7

    invoke-virtual {p7}, Ljava/lang/String;->length()I

    move-result p7

    iget-object p8, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    const/4 v1, 0x0

    invoke-virtual {v0, p6, v1, p7, p8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    int-to-float p2, p2

    int-to-float p4, p4

    const/high16 p6, 0x40000000    # 2.0f

    div-float/2addr p4, p6

    add-float/2addr p4, p2

    int-to-float p2, p3

    int-to-float p3, p5

    div-float/2addr p3, p6

    add-float/2addr p3, p2

    iget-object p2, p0, Lcom/qmdeve/blurview/TabView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    move-result p2

    int-to-float p2, p2

    div-float/2addr p2, p6

    add-float/2addr p2, p3

    iget-object p3, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {p3}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p4, p2, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void
.end method

.method private hasIcon()Z
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getIcon()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getIcon()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private hasTitle()Z
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mMenuItem:Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/util/MenuUtils$MenuItem;->getTitle()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private loadIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;
    .locals 4

    :try_start_0
    const-string v0, "?"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    iget-object v3, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v3

    invoke-virtual {v3, v1, v2, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    iget v1, v2, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object p1

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "drawable"

    iget-object v2, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1

    :cond_1
    iget-object v0, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "mipmap"

    iget-object v2, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/qmdeve/blurview/TabView;->mContext:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object p1

    :goto_0
    const-string v1, "BlurBottomNavigation"

    const-string v2, "Error loading icon: "

    invoke-static {v2, p1, v1, v0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method public contains(FFIII)Z
    .locals 0

    div-int/2addr p4, p3

    iget p3, p0, Lcom/qmdeve/blurview/TabView;->mIndex:I

    mul-int/2addr p3, p4

    add-int/2addr p4, p3

    int-to-float p3, p3

    cmpl-float p3, p1, p3

    if-ltz p3, :cond_0

    int-to-float p3, p4

    cmpg-float p1, p1, p3

    if-gtz p1, :cond_0

    const/4 p1, 0x0

    cmpl-float p1, p2, p1

    if-ltz p1, :cond_0

    int-to-float p1, p5

    cmpg-float p1, p2, p1

    if-gtz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public draw(Landroid/graphics/Canvas;IIIIZIIFZ)V
    .locals 2

    if-eqz p6, :cond_0

    goto :goto_0

    :cond_0
    move p7, p8

    :goto_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/TabView;->hasIcon()Z

    move-result v0

    invoke-direct {p0}, Lcom/qmdeve/blurview/TabView;->hasTitle()Z

    move-result v1

    invoke-direct {p0, p5, v0, v1, p9}, Lcom/qmdeve/blurview/TabView;->calculateContentHeight(IZZF)I

    move-result p6

    const/4 p8, 0x2

    invoke-static {p5, p6, p8, p3}, LLz;->d(IIII)I

    move-result p3

    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    move p5, p4

    move p8, p9

    move p9, p10

    move p4, p3

    move p3, p2

    move-object p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p9}, Lcom/qmdeve/blurview/TabView;->drawIconAndText(Landroid/graphics/Canvas;IIIIIFZ)V

    return-void

    :cond_1
    move p5, p4

    move p8, p9

    move p9, p10

    move p4, p3

    move p3, p2

    move-object p2, p1

    if-eqz v0, :cond_2

    move-object p1, p0

    invoke-direct/range {p1 .. p7}, Lcom/qmdeve/blurview/TabView;->drawIconOnly(Landroid/graphics/Canvas;IIIII)V

    return-void

    :cond_2
    if-eqz v1, :cond_3

    move-object p1, p0

    invoke-direct/range {p1 .. p9}, Lcom/qmdeve/blurview/TabView;->drawTextOnly(Landroid/graphics/Canvas;IIIIIFZ)V

    :cond_3
    return-void
.end method
