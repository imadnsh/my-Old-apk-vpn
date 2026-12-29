.class public final LCU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOr0;


# instance fields
.field public a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public synthetic constructor <init>(Z)V
    .locals 0

    iput-boolean p1, p0, LCU1;->a:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    const-string v0, "SimpleImageTranscoder"

    return-object v0
.end method

.method public b(LF00;LLJ1;LFH1;)Z
    .locals 1

    const-string v0, "encodedImage"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    sget-object p2, LLJ1;->b:LLJ1;

    :cond_0
    iget-boolean v0, p0, LCU1;->a:Z

    if-eqz v0, :cond_1

    const/16 v0, 0x800

    invoke-static {p2, p3, p1, v0}, Lpe0;->v(LLJ1;LFH1;LF00;I)I

    move-result p1

    const/4 p2, 0x1

    if-le p1, p2, :cond_1

    return p2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public c(LF00;LkZ0;LLJ1;LFH1;Landroid/graphics/ColorSpace;)Ly80;
    .locals 19

    move-object/from16 v0, p1

    move-object/from16 v1, p5

    const/16 v2, 0x55

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v3, "Out-Of-Memory during transcode"

    const-string v4, "SimpleImageTranscoder"

    const-string v5, "encodedImage"

    invoke-static {v0, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_0

    sget-object v5, LLJ1;->b:LLJ1;

    :goto_0
    move-object/from16 v6, p0

    goto :goto_1

    :cond_0
    move-object/from16 v5, p3

    goto :goto_0

    :goto_1
    iget-boolean v7, v6, LCU1;->a:Z

    const/4 v8, 0x1

    if-nez v7, :cond_1

    move v7, v8

    goto :goto_2

    :cond_1
    const/16 v7, 0x800

    move-object/from16 v9, p4

    invoke-static {v5, v9, v0, v7}, Lpe0;->v(LLJ1;LFH1;LF00;I)I

    move-result v7

    :goto_2
    new-instance v9, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v9}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    iput v7, v9, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    if-eqz v1, :cond_2

    iput-object v1, v9, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    :cond_2
    const/4 v1, 0x2

    :try_start_0
    invoke-virtual {v0}, LF00;->i()Ljava/io/InputStream;

    move-result-object v10

    const/4 v11, 0x0

    invoke-static {v10, v11, v9}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v12
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_2

    if-nez v12, :cond_3

    const-string v0, "Couldn\'t decode the EncodedImage InputStream ! "

    invoke-static {v4, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Ly80;

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Ly80;-><init>(II)V

    return-object v0

    :cond_3
    sget-object v9, LrB0;->a:Los0;

    invoke-virtual {v0}, LF00;->H()V

    iget v10, v0, LF00;->d:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-static {v5, v0}, LrB0;->a(LLJ1;LF00;)I

    move-result v0

    new-instance v5, Landroid/graphics/Matrix;

    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, -0x40800000    # -1.0f

    if-eq v0, v1, :cond_8

    const/4 v13, 0x7

    if-eq v0, v13, :cond_7

    const/4 v13, 0x4

    if-eq v0, v13, :cond_6

    const/4 v13, 0x5

    if-eq v0, v13, :cond_5

    :cond_4
    :goto_3
    move-object/from16 v17, v11

    goto :goto_5

    :cond_5
    const/high16 v0, 0x42b40000    # 90.0f

    invoke-virtual {v5, v0}, Landroid/graphics/Matrix;->setRotate(F)V

    invoke-virtual {v5, v10, v9}, Landroid/graphics/Matrix;->postScale(FF)Z

    :goto_4
    move-object/from16 v17, v5

    goto :goto_5

    :cond_6
    const/high16 v0, 0x43340000    # 180.0f

    invoke-virtual {v5, v0}, Landroid/graphics/Matrix;->setRotate(F)V

    invoke-virtual {v5, v10, v9}, Landroid/graphics/Matrix;->postScale(FF)Z

    goto :goto_4

    :cond_7
    const/high16 v0, -0x3d4c0000    # -90.0f

    invoke-virtual {v5, v0}, Landroid/graphics/Matrix;->setRotate(F)V

    invoke-virtual {v5, v10, v9}, Landroid/graphics/Matrix;->postScale(FF)Z

    goto :goto_4

    :cond_8
    invoke-virtual {v5, v10, v9}, Landroid/graphics/Matrix;->setScale(FF)V

    goto :goto_4

    :cond_9
    invoke-static {v5, v0}, LrB0;->b(LLJ1;LF00;)I

    move-result v0

    if-eqz v0, :cond_4

    new-instance v11, Landroid/graphics/Matrix;

    invoke-direct {v11}, Landroid/graphics/Matrix;-><init>()V

    int-to-float v0, v0

    invoke-virtual {v11, v0}, Landroid/graphics/Matrix;->setRotate(F)V

    goto :goto_3

    :goto_5
    if-eqz v17, :cond_a

    :try_start_1
    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v15

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v16

    const/16 v18, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v12 .. v18}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v5, v0

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object v5, v12

    goto :goto_8

    :catch_0
    move-exception v0

    move-object v5, v12

    goto :goto_7

    :cond_a
    move-object v5, v12

    :goto_6
    :try_start_2
    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    move-object/from16 v9, p2

    invoke-virtual {v5, v0, v2, v9}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    new-instance v0, Ly80;

    if-le v7, v8, :cond_b

    const/4 v8, 0x0

    :cond_b
    const/4 v2, 0x7

    invoke-direct {v0, v8, v2}, Ly80;-><init>(II)V
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->recycle()V

    return-object v0

    :catchall_1
    move-exception v0

    goto :goto_8

    :catch_1
    move-exception v0

    :goto_7
    :try_start_3
    invoke-static {v4, v3, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ly80;

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Ly80;-><init>(II)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->recycle()V

    return-object v0

    :goto_8
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->recycle()V

    throw v0

    :catch_2
    move-exception v0

    invoke-static {v4, v3, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ly80;

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Ly80;-><init>(II)V

    return-object v0
.end method

.method public d(Ler0;)Z
    .locals 1

    const-string v0, "imageFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LDO;->k:Ler0;

    if-eq p1, v0, :cond_1

    sget-object v0, LDO;->a:Ler0;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public e(ILandroid/view/View;)Z
    .locals 4

    const/16 v0, 0x2e

    const/4 v1, 0x0

    if-ne p1, v0, :cond_1

    instance-of p1, p2, Landroid/widget/EditText;

    if-nez p1, :cond_1

    iget-boolean p1, p0, LCU1;->a:Z

    const/4 p2, 0x1

    if-eqz p1, :cond_0

    iput-boolean v1, p0, LCU1;->a:Z

    return p2

    :cond_0
    iput-boolean p2, p0, LCU1;->a:Z

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p2, LPP;

    const/4 v0, 0x6

    invoke-direct {p2, p0, v0}, LPP;-><init>(Ljava/lang/Object;I)V

    const-wide/16 v2, 0xc8

    invoke-virtual {p1, p2, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return v1
.end method
