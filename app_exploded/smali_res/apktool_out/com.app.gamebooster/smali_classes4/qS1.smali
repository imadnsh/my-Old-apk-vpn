.class public abstract LqS1;
.super LRq;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private createdSize:J

.field private internalTransformShader:LHd2;

.field private transform:[F


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, LRq;-><init>()V

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LqS1;->createdSize:J

    return-void
.end method


# virtual methods
.method public final applyTo-Pq9zytI(JLfl1;F)V
    .locals 4

    iget-object v0, p0, LqS1;->internalTransformShader:LHd2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-wide v2, p0, LqS1;->createdSize:J

    invoke-static {v2, v3, p1, p2}, LoV1;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_5

    :cond_0
    invoke-static {p1, p2}, LoV1;->e(J)Z

    move-result v0

    if-eqz v0, :cond_1

    iput-object v1, p0, LqS1;->internalTransformShader:LHd2;

    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide p1, p0, LqS1;->createdSize:J

    move-object v0, v1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LqS1;->internalTransformShader:LHd2;

    if-nez v0, :cond_2

    new-instance v0, LHd2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LqS1;->internalTransformShader:LHd2;

    :cond_2
    iget-object v2, p0, LqS1;->transform:[F

    if-eqz v2, :cond_3

    invoke-virtual {v0, v2}, LHd2;->a([F)V

    :cond_3
    invoke-virtual {p0, p1, p2}, LqS1;->createShader-uvyYCjk(J)Landroid/graphics/Shader;

    move-result-object v2

    iget-object v3, v0, LHd2;->a:Landroid/graphics/Matrix;

    if-eqz v3, :cond_4

    if-eqz v2, :cond_4

    invoke-virtual {v2, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    :cond_4
    iput-object v2, v0, LHd2;->b:Landroid/graphics/Shader;

    iput-object v0, p0, LqS1;->internalTransformShader:LHd2;

    iput-wide p1, p0, LqS1;->createdSize:J

    :cond_5
    :goto_0
    check-cast p3, Laa;

    iget-object p1, p3, Laa;->b:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    move-result p1

    invoke-static {p1}, LyB2;->e(I)J

    move-result-wide p1

    sget-wide v2, Lzz;->b:J

    invoke-static {p1, p2, v2, v3}, Lzz;->c(JJ)Z

    move-result p1

    if-nez p1, :cond_6

    invoke-virtual {p3, v2, v3}, Laa;->g(J)V

    :cond_6
    iget-object p1, p3, Laa;->c:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Shader;

    if-eqz v0, :cond_7

    iget-object p2, v0, LHd2;->b:Landroid/graphics/Shader;

    goto :goto_1

    :cond_7
    move-object p2, v1

    :goto_1
    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    if-eqz v0, :cond_8

    iget-object v1, v0, LHd2;->b:Landroid/graphics/Shader;

    :cond_8
    invoke-virtual {p3, v1}, Laa;->j(Landroid/graphics/Shader;)V

    :cond_9
    iget-object p1, p3, Laa;->b:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->getAlpha()I

    move-result p1

    int-to-float p1, p1

    const/high16 p2, 0x437f0000    # 255.0f

    div-float/2addr p1, p2

    cmpg-float p1, p1, p4

    if-nez p1, :cond_a

    return-void

    :cond_a
    invoke-virtual {p3, p4}, Laa;->e(F)V

    return-void
.end method

.method public abstract createShader-uvyYCjk(J)Landroid/graphics/Shader;
.end method

.method public final getTransform-3i98HWw()[F
    .locals 1

    iget-object v0, p0, LqS1;->transform:[F

    return-object v0
.end method

.method public final setTransform-Q8lPUPs([F)V
    .locals 1

    iput-object p1, p0, LqS1;->transform:[F

    iget-object v0, p0, LqS1;->internalTransformShader:LHd2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LHd2;->a([F)V

    :cond_0
    return-void
.end method
