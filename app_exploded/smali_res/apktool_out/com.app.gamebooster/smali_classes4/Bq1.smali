.class public final LBq1;
.super Landroid/view/animation/Animation;
.source "SourceFile"

# interfaces
.implements LeJ0;


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:I

.field public g:I

.field public h:I

.field public i:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;IIII)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LBq1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0, p2, p3, p4, p5}, LBq1;->a(IIII)V

    return-void
.end method


# virtual methods
.method public final a(IIII)V
    .locals 3

    iget-object v0, p0, LBq1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getX()F

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    move-result v2

    sub-float/2addr v1, v2

    iput v1, p0, LBq1;->b:F

    invoke-virtual {v0}, Landroid/view/View;->getY()F

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    move-result v2

    sub-float/2addr v1, v2

    iput v1, p0, LBq1;->c:F

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    iput v1, p0, LBq1;->f:I

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    iput v0, p0, LBq1;->g:I

    int-to-float p1, p1

    iget v1, p0, LBq1;->b:F

    sub-float/2addr p1, v1

    iput p1, p0, LBq1;->d:F

    int-to-float p1, p2

    iget p2, p0, LBq1;->c:F

    sub-float/2addr p1, p2

    iput p1, p0, LBq1;->e:F

    iget p1, p0, LBq1;->f:I

    sub-int/2addr p3, p1

    iput p3, p0, LBq1;->h:I

    sub-int/2addr p4, v0

    iput p4, p0, LBq1;->i:I

    :cond_0
    return-void
.end method

.method public final applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 5

    const-string v0, "t"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LBq1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    if-eqz p2, :cond_0

    iget v0, p0, LBq1;->b:F

    iget v1, p0, LBq1;->d:F

    mul-float/2addr v1, p1

    add-float/2addr v1, v0

    iget v0, p0, LBq1;->c:F

    iget v2, p0, LBq1;->e:F

    mul-float/2addr v2, p1

    add-float/2addr v2, v0

    iget v0, p0, LBq1;->f:I

    int-to-float v0, v0

    iget v3, p0, LBq1;->h:I

    int-to-float v3, v3

    mul-float/2addr v3, p1

    add-float/2addr v3, v0

    iget v0, p0, LBq1;->g:I

    int-to-float v0, v0

    iget v4, p0, LBq1;->i:I

    int-to-float v4, v4

    mul-float/2addr v4, p1

    add-float/2addr v4, v0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v0

    add-float/2addr v1, v3

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    add-float/2addr v2, v4

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-virtual {p2, p1, v0, v1, v2}, Landroid/view/View;->layout(IIII)V

    :cond_0
    return-void
.end method

.method public final willChangeBounds()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
