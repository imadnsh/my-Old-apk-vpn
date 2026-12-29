.class public final Lro;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lmo1;

.field public final b:Lyo;

.field public final c:LxZ1;

.field public final d:Lsc;

.field public final e:Z

.field public final f:Lzo;

.field public final g:LsN;

.field public final h:Landroid/graphics/Bitmap$Config;

.field public final i:Landroid/graphics/Paint;

.field public j:Landroid/graphics/Rect;

.field public k:I

.field public l:I


# direct methods
.method public constructor <init>(Lmo1;Lyo;LxZ1;Lsc;ZLzo;LsN;)V
    .locals 1

    const-string v0, "platformBitmapFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lro;->a:Lmo1;

    iput-object p2, p0, Lro;->b:Lyo;

    iput-object p3, p0, Lro;->c:LxZ1;

    iput-object p4, p0, Lro;->d:Lsc;

    iput-boolean p5, p0, Lro;->e:Z

    iput-object p6, p0, Lro;->f:Lzo;

    iput-object p7, p0, Lro;->g:LsN;

    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object p1, p0, Lro;->h:Landroid/graphics/Bitmap$Config;

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x6

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lro;->i:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    new-instance p1, Landroid/graphics/Matrix;

    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    invoke-virtual {p0}, Lro;->d()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-boolean v0, p0, Lro;->e:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lro;->f:Lzo;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lzo;->b()V

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lro;->b:Lyo;

    invoke-interface {v0}, Lyo;->clear()V

    return-void
.end method

.method public final b(ILAN;Landroid/graphics/Canvas;I)Z
    .locals 4

    if-eqz p2, :cond_3

    invoke-static {p2}, LAN;->C(LAN;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    iget-object v1, p0, Lro;->j:Landroid/graphics/Rect;

    iget-object v2, p0, Lro;->i:Landroid/graphics/Paint;

    if-nez v1, :cond_1

    const/4 v1, 0x0

    invoke-virtual {p3, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    const/4 v3, 0x0

    invoke-virtual {p3, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    :goto_0
    const/4 p3, 0x3

    if-eq p4, p3, :cond_2

    iget-boolean p3, p0, Lro;->e:Z

    if-nez p3, :cond_2

    iget-object p3, p0, Lro;->b:Lyo;

    invoke-interface {p3, p1, p2}, Lyo;->m(ILAN;)V

    :cond_2
    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final c(Landroid/graphics/Canvas;II)Z
    .locals 10

    const/4 v0, 0x0

    :try_start_0
    iget-boolean v1, p0, Lro;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_4

    iget-object p3, p0, Lro;->f:Lzo;

    if-eqz p3, :cond_0

    :try_start_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    move-result v4

    invoke-interface {p3, p2, v1, v4}, Lzo;->a(III)LAN;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_9

    :cond_0
    move-object p2, v0

    :goto_0
    if-eqz p2, :cond_2

    :try_start_2
    invoke-virtual {p2}, LAN;->A()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/graphics/Bitmap;

    iget-object v1, p0, Lro;->i:Landroid/graphics/Paint;

    iget-object v2, p0, Lro;->j:Landroid/graphics/Rect;

    if-nez v2, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p1, p3, v0, v0, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    invoke-virtual {p1, p3, v0, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_1
    invoke-virtual {p2}, LAN;->close()V

    return v3

    :goto_2
    move-object v0, p2

    goto/16 :goto_9

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    if-eqz p3, :cond_3

    :try_start_3
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    move-result p1

    invoke-interface {p3, v0, p1}, Lzo;->d(II)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :cond_3
    invoke-static {p2}, LAN;->h(LAN;)V

    return v2

    :cond_4
    iget-object v1, p0, Lro;->b:Lyo;

    const/4 v4, -0x1

    if-eqz p3, :cond_f

    iget-object v5, p0, Lro;->d:Lsc;

    const/4 v6, 0x2

    if-eq p3, v3, :cond_a

    const/4 v7, 0x3

    if-eq p3, v6, :cond_6

    if-eq p3, v7, :cond_5

    goto :goto_4

    :cond_5
    :try_start_4
    invoke-interface {v1}, Lyo;->j()LAN;

    move-result-object v0

    invoke-virtual {p0, p2, v0, p1, v7}, Lro;->b(ILAN;Landroid/graphics/Canvas;I)Z

    move-result p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move v3, v4

    goto/16 :goto_7

    :cond_6
    :try_start_5
    iget-object p3, p0, Lro;->a:Lmo1;

    iget v1, p0, Lro;->k:I

    iget v8, p0, Lro;->l:I

    iget-object v9, p0, Lro;->h:Landroid/graphics/Bitmap$Config;

    invoke-virtual {p3, v1, v8, v9}, Lmo1;->a(IILandroid/graphics/Bitmap$Config;)LAN;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    invoke-virtual {v0}, LAN;->A()Z

    move-result p3

    if-nez p3, :cond_7

    move p3, v2

    goto :goto_3

    :cond_7
    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/graphics/Bitmap;

    invoke-virtual {v5, p2, p3}, Lsc;->f(ILandroid/graphics/Bitmap;)Z

    move-result p3

    if-nez p3, :cond_8

    invoke-virtual {v0}, LAN;->close()V

    :cond_8
    :goto_3
    if-eqz p3, :cond_9

    invoke-virtual {p0, p2, v0, p1, v6}, Lro;->b(ILAN;Landroid/graphics/Canvas;I)Z

    move-result p3

    if-eqz p3, :cond_9

    move v2, v3

    :cond_9
    move p3, v2

    move v3, v7

    goto :goto_7

    :catch_0
    move-exception p1

    const-class p2, Lro;

    const-string p3, "Failed to create frame bitmap"

    invoke-static {p2, p3, p1}, Lv50;->p(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_4
    return v2

    :cond_a
    invoke-interface {v1}, Lyo;->l()LAN;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-virtual {v0}, LAN;->A()Z

    move-result p3

    if-nez p3, :cond_b

    goto :goto_5

    :cond_b
    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/graphics/Bitmap;

    invoke-virtual {v5, p2, p3}, Lsc;->f(ILandroid/graphics/Bitmap;)Z

    move-result p3

    if-nez p3, :cond_d

    invoke-virtual {v0}, LAN;->close()V

    goto :goto_6

    :cond_c
    :goto_5
    move p3, v2

    :cond_d
    :goto_6
    if-eqz p3, :cond_e

    invoke-virtual {p0, p2, v0, p1, v3}, Lro;->b(ILAN;Landroid/graphics/Canvas;I)Z

    move-result p3

    if-eqz p3, :cond_e

    move v2, v3

    :cond_e
    move p3, v2

    move v3, v6

    goto :goto_7

    :cond_f
    invoke-interface {v1, p2}, Lyo;->p(I)LAN;

    move-result-object v0

    invoke-virtual {p0, p2, v0, p1, v2}, Lro;->b(ILAN;Landroid/graphics/Canvas;I)Z

    move-result p3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_7
    invoke-static {v0}, LAN;->h(LAN;)V

    if-nez p3, :cond_11

    if-ne v3, v4, :cond_10

    goto :goto_8

    :cond_10
    invoke-virtual {p0, p1, p2, v3}, Lro;->c(Landroid/graphics/Canvas;II)Z

    move-result p1

    return p1

    :cond_11
    :goto_8
    return p3

    :goto_9
    invoke-static {v0}, LAN;->h(LAN;)V

    throw p1
.end method

.method public final d()V
    .locals 3

    iget-object v0, p0, Lro;->d:Lsc;

    iget-object v1, v0, Lsc;->c:Ljava/lang/Object;

    check-cast v1, Ltc;

    iget-object v1, v1, Ltc;->c:Lcom/facebook/animated/gif/GifImage;

    invoke-virtual {v1}, Lcom/facebook/animated/gif/GifImage;->k()I

    move-result v1

    iput v1, p0, Lro;->k:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    iget-object v1, p0, Lro;->j:Landroid/graphics/Rect;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    iput v1, p0, Lro;->k:I

    :cond_1
    iget-object v0, v0, Lsc;->c:Ljava/lang/Object;

    check-cast v0, Ltc;

    iget-object v0, v0, Ltc;->c:Lcom/facebook/animated/gif/GifImage;

    invoke-virtual {v0}, Lcom/facebook/animated/gif/GifImage;->h()I

    move-result v0

    iput v0, p0, Lro;->l:I

    if-ne v0, v2, :cond_3

    iget-object v0, p0, Lro;->j:Landroid/graphics/Rect;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v2

    :cond_2
    iput v2, p0, Lro;->l:I

    :cond_3
    return-void
.end method
