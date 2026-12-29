.class public Lcom/qmdeve/blurview/transform/glide/BlurTransformation;
.super LLo;
.source "SourceFile"


# static fields
.field private static final BLUR_NATIVE:Lcom/qmdeve/blurview/BlurNative;

.field private static final ID:Ljava/lang/String; = "com.qmdeve.blurview.transform.glide.BlurTransformation"

.field private static final ID_BYTES:[B


# instance fields
.field private final blurRadius:F

.field private final roundedCorners:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "com.qmdeve.blurview.transform.glide.BlurTransformation"

    sget-object v1, LKF0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    sput-object v0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->ID_BYTES:[B

    new-instance v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-direct {v0}, Lcom/qmdeve/blurview/BlurNative;-><init>()V

    sput-object v0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->BLUR_NATIVE:Lcom/qmdeve/blurview/BlurNative;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/high16 v0, 0x41c80000    # 25.0f

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;-><init>(FF)V

    return-void
.end method

.method public constructor <init>(F)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;-><init>(FF)V

    return-void
.end method

.method public constructor <init>(FF)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->blurRadius:F

    .line 5
    iput p2, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->roundedCorners:F

    return-void
.end method

.method private applyCornerRadius(LJo;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .locals 6

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p2

    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->getSafeConfig(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap$Config;

    move-result-object v2

    invoke-interface {p1, v0, v1, v2}, LJo;->i(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    new-instance v2, Landroid/graphics/Canvas;

    invoke-direct {v2, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    new-instance v3, Landroid/graphics/Paint;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, Landroid/graphics/Paint;-><init>(I)V

    new-instance v4, Landroid/graphics/RectF;

    int-to-float v0, v0

    int-to-float v1, v1

    const/4 v5, 0x0

    invoke-direct {v4, v5, v5, v0, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    invoke-virtual {v2, v4, p3, p3, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    new-instance p3, Landroid/graphics/PorterDuffXfermode;

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p3, v0}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v3, p3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    invoke-virtual {v2, p2, v5, v5, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    return-object p1
.end method

.method private getSafeConfig(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap$Config;
    .locals 0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object p1

    if-nez p1, :cond_0

    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :cond_0
    return-object p1
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;

    iget v0, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->blurRadius:F

    iget v2, p1, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->blurRadius:F

    sub-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const v2, 0x3c23d70a    # 0.01f

    cmpg-float v0, v0, v2

    if-gez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->roundedCorners:F

    iget p1, p1, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->roundedCorners:F

    sub-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    cmpg-float p1, p1, v2

    if-gez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->blurRadius:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Float;->hashCode()I

    move-result v0

    const v1, -0x6aa9a818

    add-int/2addr v0, v1

    iget v1, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->roundedCorners:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Float;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public transform(LJo;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 1

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p3

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p4

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->getSafeConfig(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap$Config;

    move-result-object v0

    invoke-interface {p1, p3, p4, v0}, LJo;->i(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p3

    sget-object p4, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->BLUR_NATIVE:Lcom/qmdeve/blurview/BlurNative;

    iget v0, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->blurRadius:F

    invoke-virtual {p4, p3, v0}, Lcom/qmdeve/blurview/BlurNative;->prepare(Landroid/graphics/Bitmap;F)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p4, p2, p3}, Lcom/qmdeve/blurview/BlurNative;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    iget p2, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->roundedCorners:F

    const/4 p4, 0x0

    cmpl-float p4, p2, p4

    if-lez p4, :cond_2

    invoke-direct {p0, p1, p3, p2}, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->applyCornerRadius(LJo;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object p2

    if-eq p2, p3, :cond_1

    invoke-interface {p1, p3}, LJo;->b(Landroid/graphics/Bitmap;)V

    :cond_1
    return-object p2

    :cond_2
    return-object p3

    :cond_3
    if-eq p3, p2, :cond_4

    invoke-interface {p1, p3}, LJo;->b(Landroid/graphics/Bitmap;)V

    :cond_4
    :goto_0
    return-object p2
.end method

.method public updateDiskCacheKey(Ljava/security/MessageDigest;)V
    .locals 2

    sget-object v0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->ID_BYTES:[B

    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    iget v0, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->blurRadius:F

    invoke-static {v0}, Ljava/lang/Float;->toString(F)Ljava/lang/String;

    move-result-object v0

    sget-object v1, LKF0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    iget v0, p0, Lcom/qmdeve/blurview/transform/glide/BlurTransformation;->roundedCorners:F

    invoke-static {v0}, Ljava/lang/Float;->toString(F)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    return-void
.end method
