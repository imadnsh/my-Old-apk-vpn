.class public final LHd2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/graphics/Matrix;

.field public b:Landroid/graphics/Shader;


# virtual methods
.method public final a([F)V
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LHd2;->a:Landroid/graphics/Matrix;

    goto :goto_0

    :cond_0
    iget-object v0, p0, LHd2;->a:Landroid/graphics/Matrix;

    if-nez v0, :cond_1

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, LHd2;->a:Landroid/graphics/Matrix;

    :cond_1
    invoke-static {v0, p1}, LFB1;->D0(Landroid/graphics/Matrix;[F)V

    move-object p1, v0

    :goto_0
    iget-object v0, p0, LHd2;->b:Landroid/graphics/Shader;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    :cond_2
    return-void
.end method
