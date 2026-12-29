.class public final LDS1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBS1;


# instance fields
.field public a:LUv2;

.field public b:LUv2;

.field public c:LUv2;

.field public d:LUv2;

.field public e:LCG;

.field public f:LCG;

.field public g:LCG;

.field public h:LCG;

.field public i:LeZ;

.field public j:LeZ;

.field public k:LeZ;

.field public l:LeZ;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LDS1;->a:LUv2;

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LDS1;->b:LUv2;

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LDS1;->c:LUv2;

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LDS1;->d:LUv2;

    new-instance v0, Lw;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LDS1;->e:LCG;

    new-instance v0, Lw;

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LDS1;->f:LCG;

    new-instance v0, Lw;

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LDS1;->g:LCG;

    new-instance v0, Lw;

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LDS1;->h:LCG;

    new-instance v0, LeZ;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LDS1;->i:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LDS1;->j:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LDS1;->k:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LDS1;->l:LeZ;

    return-void
.end method

.method public static e(Landroid/content/Context;II)LCS1;
    .locals 2

    new-instance v0, Lw;

    const/4 v1, 0x0

    int-to-float v1, v1

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    invoke-static {p0, p1, p2, v0}, LDS1;->f(Landroid/content/Context;IILw;)LCS1;

    move-result-object p0

    return-object p0
.end method

.method public static f(Landroid/content/Context;IILw;)LCS1;
    .locals 6

    new-instance v0, Landroid/view/ContextThemeWrapper;

    invoke-direct {v0, p0, p1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    const/4 p0, 0x1

    if-eqz p2, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    invoke-virtual {p1, p2, p0}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_0
    sget-object p1, LRv1;->F:[I

    invoke-virtual {v0, p1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x0

    :try_start_0
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    const/4 v0, 0x3

    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    const/4 v1, 0x4

    invoke-virtual {p1, v1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    const/4 v2, 0x2

    invoke-virtual {p1, v2, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    invoke-virtual {p1, p0, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p0

    const/4 p2, 0x5

    invoke-static {p1, p2, p3}, LDS1;->h(Landroid/content/res/TypedArray;ILCG;)LCG;

    move-result-object p2

    const/16 p3, 0x8

    invoke-static {p1, p3, p2}, LDS1;->h(Landroid/content/res/TypedArray;ILCG;)LCG;

    move-result-object p3

    const/16 v3, 0x9

    invoke-static {p1, v3, p2}, LDS1;->h(Landroid/content/res/TypedArray;ILCG;)LCG;

    move-result-object v3

    const/4 v4, 0x7

    invoke-static {p1, v4, p2}, LDS1;->h(Landroid/content/res/TypedArray;ILCG;)LCG;

    move-result-object v4

    const/4 v5, 0x6

    invoke-static {p1, v5, p2}, LDS1;->h(Landroid/content/res/TypedArray;ILCG;)LCG;

    move-result-object p2

    new-instance v5, LCS1;

    invoke-direct {v5}, LCS1;-><init>()V

    invoke-static {v0}, LZI;->p(I)LUv2;

    move-result-object v0

    iput-object v0, v5, LCS1;->a:LUv2;

    invoke-static {v0}, LCS1;->b(LUv2;)V

    iput-object p3, v5, LCS1;->e:LCG;

    invoke-static {v1}, LZI;->p(I)LUv2;

    move-result-object p3

    iput-object p3, v5, LCS1;->b:LUv2;

    invoke-static {p3}, LCS1;->b(LUv2;)V

    iput-object v3, v5, LCS1;->f:LCG;

    invoke-static {v2}, LZI;->p(I)LUv2;

    move-result-object p3

    iput-object p3, v5, LCS1;->c:LUv2;

    invoke-static {p3}, LCS1;->b(LUv2;)V

    iput-object v4, v5, LCS1;->g:LCG;

    invoke-static {p0}, LZI;->p(I)LUv2;

    move-result-object p0

    iput-object p0, v5, LCS1;->d:LUv2;

    invoke-static {p0}, LCS1;->b(LUv2;)V

    iput-object p2, v5, LCS1;->h:LCG;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-object v5

    :catchall_0
    move-exception p0

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    throw p0
.end method

.method public static g(Landroid/content/Context;Landroid/util/AttributeSet;II)LCS1;
    .locals 3

    new-instance v0, Lw;

    const/4 v1, 0x0

    int-to-float v2, v1

    invoke-direct {v0, v2}, Lw;-><init>(F)V

    sget-object v2, LRv1;->w:[I

    invoke-virtual {p0, p1, v2, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    const/4 p3, 0x1

    invoke-virtual {p1, p3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-static {p0, p2, p3, v0}, LDS1;->f(Landroid/content/Context;IILw;)LCS1;

    move-result-object p0

    return-object p0
.end method

.method public static h(Landroid/content/res/TypedArray;ILCG;)LCG;
    .locals 2

    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p1, Landroid/util/TypedValue;->type:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_1

    new-instance p2, Lw;

    iget p1, p1, Landroid/util/TypedValue;->data:I

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    invoke-static {p1, p0}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result p0

    int-to-float p0, p0

    invoke-direct {p2, p0}, Lw;-><init>(F)V

    return-object p2

    :cond_1
    const/4 p0, 0x6

    if-ne v0, p0, :cond_2

    new-instance p0, LoG1;

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2, p2}, Landroid/util/TypedValue;->getFraction(FF)F

    move-result p1

    invoke-direct {p0, p1}, LoG1;-><init>(F)V

    return-object p0

    :cond_2
    :goto_0
    return-object p2
.end method


# virtual methods
.method public final a(F)LDS1;
    .locals 2

    invoke-virtual {p0}, LDS1;->k()LCS1;

    move-result-object v0

    new-instance v1, Lw;

    invoke-direct {v1, p1}, Lw;-><init>(F)V

    iput-object v1, v0, LCS1;->e:LCG;

    new-instance v1, Lw;

    invoke-direct {v1, p1}, Lw;-><init>(F)V

    iput-object v1, v0, LCS1;->f:LCG;

    new-instance v1, Lw;

    invoke-direct {v1, p1}, Lw;-><init>(F)V

    iput-object v1, v0, LCS1;->g:LCG;

    new-instance v1, Lw;

    invoke-direct {v1, p1}, Lw;-><init>(F)V

    iput-object v1, v0, LCS1;->h:LCG;

    invoke-virtual {v0}, LCS1;->a()LDS1;

    move-result-object p1

    return-object p1
.end method

.method public final b([I)LDS1;
    .locals 0

    return-object p0
.end method

.method public final c()LDS1;
    .locals 0

    return-object p0
.end method

.method public final d(LoG1;)LDS1;
    .locals 1

    invoke-virtual {p0}, LDS1;->k()LCS1;

    move-result-object v0

    iput-object p1, v0, LCS1;->e:LCG;

    iput-object p1, v0, LCS1;->f:LCG;

    iput-object p1, v0, LCS1;->g:LCG;

    iput-object p1, v0, LCS1;->h:LCG;

    invoke-virtual {v0}, LCS1;->a()LDS1;

    move-result-object p1

    return-object p1
.end method

.method public final i(Landroid/graphics/RectF;)Z
    .locals 5

    iget-object v0, p0, LDS1;->l:LeZ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, LeZ;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, LDS1;->j:LeZ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LDS1;->i:LeZ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LDS1;->k:LeZ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iget-object v1, p0, LDS1;->e:LCG;

    invoke-interface {v1, p1}, LCG;->a(Landroid/graphics/RectF;)F

    move-result v1

    iget-object v4, p0, LDS1;->f:LCG;

    invoke-interface {v4, p1}, LCG;->a(Landroid/graphics/RectF;)F

    move-result v4

    cmpl-float v4, v4, v1

    if-nez v4, :cond_1

    iget-object v4, p0, LDS1;->h:LCG;

    invoke-interface {v4, p1}, LCG;->a(Landroid/graphics/RectF;)F

    move-result v4

    cmpl-float v4, v4, v1

    if-nez v4, :cond_1

    iget-object v4, p0, LDS1;->g:LCG;

    invoke-interface {v4, p1}, LCG;->a(Landroid/graphics/RectF;)F

    move-result p1

    cmpl-float p1, p1, v1

    if-nez p1, :cond_1

    move p1, v3

    goto :goto_1

    :cond_1
    move p1, v2

    :goto_1
    if-eqz v0, :cond_2

    if-eqz p1, :cond_2

    iget-object p1, p0, LDS1;->b:LUv2;

    instance-of p1, p1, LUJ1;

    if-eqz p1, :cond_2

    iget-object p1, p0, LDS1;->a:LUv2;

    instance-of p1, p1, LUJ1;

    if-eqz p1, :cond_2

    iget-object p1, p0, LDS1;->c:LUv2;

    instance-of p1, p1, LUJ1;

    if-eqz p1, :cond_2

    iget-object p1, p0, LDS1;->d:LUv2;

    instance-of p1, p1, LUJ1;

    if-eqz p1, :cond_2

    return v3

    :cond_2
    return v2
.end method

.method public final j()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k()LCS1;
    .locals 2

    new-instance v0, LCS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LDS1;->a:LUv2;

    iput-object v1, v0, LCS1;->a:LUv2;

    iget-object v1, p0, LDS1;->b:LUv2;

    iput-object v1, v0, LCS1;->b:LUv2;

    iget-object v1, p0, LDS1;->c:LUv2;

    iput-object v1, v0, LCS1;->c:LUv2;

    iget-object v1, p0, LDS1;->d:LUv2;

    iput-object v1, v0, LCS1;->d:LUv2;

    iget-object v1, p0, LDS1;->e:LCG;

    iput-object v1, v0, LCS1;->e:LCG;

    iget-object v1, p0, LDS1;->f:LCG;

    iput-object v1, v0, LCS1;->f:LCG;

    iget-object v1, p0, LDS1;->g:LCG;

    iput-object v1, v0, LCS1;->g:LCG;

    iget-object v1, p0, LDS1;->h:LCG;

    iput-object v1, v0, LCS1;->h:LCG;

    iget-object v1, p0, LDS1;->i:LeZ;

    iput-object v1, v0, LCS1;->i:LeZ;

    iget-object v1, p0, LDS1;->j:LeZ;

    iput-object v1, v0, LCS1;->j:LeZ;

    iget-object v1, p0, LDS1;->k:LeZ;

    iput-object v1, v0, LCS1;->k:LeZ;

    iget-object v1, p0, LDS1;->l:LeZ;

    iput-object v1, v0, LCS1;->l:LeZ;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LDS1;->e:LCG;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LDS1;->f:LCG;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LDS1;->g:LCG;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LDS1;->h:LCG;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
