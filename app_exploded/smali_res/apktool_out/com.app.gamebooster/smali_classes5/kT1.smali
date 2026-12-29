.class public abstract LkT1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/HashMap;

.field public static b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LkT1;->a:Ljava/util/HashMap;

    return-void
.end method

.method public static a(Landroid/view/View;J)Landroid/graphics/Bitmap;
    .locals 12

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LkT1;->a:Ljava/util/HashMap;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LjT1;

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    if-lez v1, :cond_a

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    if-gtz v1, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    const/4 v2, 0x3

    div-int/2addr v1, v2

    const/4 v3, 0x1

    if-ge v1, v3, :cond_2

    move v1, v3

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    div-int/2addr v4, v2

    if-ge v4, v3, :cond_3

    move v4, v3

    :cond_3
    iget-object v5, v0, LjT1;->a:Landroid/graphics/Bitmap;

    const/4 v6, 0x0

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-ne v7, v1, :cond_5

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v7

    if-eq v7, v4, :cond_4

    goto :goto_0

    :cond_4
    move v7, v6

    goto :goto_1

    :cond_5
    :goto_0
    move v7, v3

    :goto_1
    if-eqz v7, :cond_7

    iget-object v5, v0, LjT1;->a:Landroid/graphics/Bitmap;

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    :cond_6
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v1, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v5

    iput-object v5, v0, LjT1;->a:Landroid/graphics/Bitmap;

    new-instance v1, Landroid/graphics/Canvas;

    invoke-direct {v1, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object v1, v0, LjT1;->b:Landroid/graphics/Canvas;

    const-wide/16 v8, 0x0

    iput-wide v8, v0, LjT1;->c:J

    :cond_7
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v8

    if-nez v7, :cond_8

    iget-wide v10, v0, LjT1;->c:J

    sub-long v10, v8, v10

    cmp-long p1, v10, p1

    if-gez p1, :cond_8

    goto :goto_2

    :cond_8
    iget-object p1, v0, LjT1;->b:Landroid/graphics/Canvas;

    if-nez p1, :cond_9

    :goto_2
    return-object v5

    :cond_9
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, Landroid/graphics/Bitmap;->eraseColor(I)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result p2

    const/high16 v1, 0x3f800000    # 1.0f

    int-to-float v2, v2

    div-float/2addr v1, v2

    invoke-virtual {p1, v1, v1}, Landroid/graphics/Canvas;->scale(FF)V

    sput-boolean v3, LkT1;->b:Z

    :try_start_0
    invoke-virtual {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sput-boolean v6, LkT1;->b:Z

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    iput-wide v8, v0, LjT1;->c:J

    iget-wide p0, v0, LjT1;->e:J

    const-wide/16 v1, 0x1

    add-long/2addr p0, v1

    iput-wide p0, v0, LjT1;->e:J

    return-object v5

    :catchall_0
    move-exception p0

    sput-boolean v6, LkT1;->b:Z

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    throw p0

    :catch_0
    sput-boolean v6, LkT1;->b:Z

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-object v5

    :cond_a
    :goto_3
    const/4 p0, 0x0

    return-object p0
.end method
