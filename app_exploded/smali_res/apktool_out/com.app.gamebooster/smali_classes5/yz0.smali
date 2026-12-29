.class public final Lyz0;
.super LCm;
.source "SourceFile"


# instance fields
.field public final c:I

.field public final d:I

.field public e:LtU1;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-lez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x2

    iput v0, p0, Lyz0;->c:I

    iput p1, p0, Lyz0;->d:I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method


# virtual methods
.method public final b()LOs;
    .locals 4

    iget-object v0, p0, Lyz0;->e:LtU1;

    if-nez v0, :cond_0

    const-string v0, "i"

    const-string v1, "r"

    iget v2, p0, Lyz0;->c:I

    iget v3, p0, Lyz0;->d:I

    invoke-static {v2, v0, v3, v1}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LtU1;

    invoke-direct {v1, v0}, LtU1;-><init>(Ljava/lang/String;)V

    iput-object v1, p0, Lyz0;->e:LtU1;

    :cond_0
    iget-object v0, p0, Lyz0;->e:LtU1;

    return-object v0
.end method

.method public final c(Landroid/graphics/Bitmap;)V
    .locals 2

    iget v0, p0, Lyz0;->c:I

    iget v1, p0, Lyz0;->d:I

    invoke-static {v0, v1, p1}, Lcom/facebook/imagepipeline/nativecode/NativeBlurFilter;->a(IILandroid/graphics/Bitmap;)V

    return-void
.end method
