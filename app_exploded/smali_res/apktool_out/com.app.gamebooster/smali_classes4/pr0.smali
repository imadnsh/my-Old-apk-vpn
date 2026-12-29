.class public final Lpr0;
.super Lym;
.source "SourceFile"


# instance fields
.field public final D:LCI0;

.field public final E:Landroid/graphics/Rect;

.field public final F:Landroid/graphics/Rect;

.field public final G:Landroid/graphics/RectF;

.field public final H:LLU0;

.field public I:Lxl2;

.field public J:Lxl2;

.field public final K:LKX;

.field public L:Lrd1;

.field public M:Ldm;


# direct methods
.method public constructor <init>(LIU0;LKI0;)V
    .locals 3

    invoke-direct {p0, p1, p2}, Lym;-><init>(LIU0;LKI0;)V

    new-instance v0, LCI0;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LCI0;-><init>(II)V

    iput-object v0, p0, Lpr0;->D:LCI0;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lpr0;->E:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lpr0;->F:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lpr0;->G:Landroid/graphics/RectF;

    iget-object p2, p2, LKI0;->g:Ljava/lang/String;

    iget-object p1, p1, LIU0;->a:LuU0;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LuU0;->c()Ljava/util/Map;

    move-result-object p1

    check-cast p1, Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LLU0;

    :goto_0
    iput-object p1, p0, Lpr0;->H:LLU0;

    iget-object p1, p0, Lym;->p:LKI0;

    iget-object p1, p1, LKI0;->x:LsN;

    if-eqz p1, :cond_1

    new-instance p2, LKX;

    invoke-direct {p2, p0, p0, p1}, LKX;-><init>(Lym;Lym;LsN;)V

    iput-object p2, p0, Lpr0;->K:LKX;

    :cond_1
    return-void
.end method


# virtual methods
.method public final e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 3

    invoke-super {p0, p1, p2, p3}, Lym;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    iget-object p2, p0, Lpr0;->H:LLU0;

    if-eqz p2, :cond_2

    iget p3, p2, LLU0;->b:I

    iget p2, p2, LLU0;->a:I

    invoke-static {}, Ljl2;->c()F

    move-result v0

    iget-object v1, p0, Lym;->o:LIU0;

    iget-boolean v1, v1, LIU0;->o:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    int-to-float p2, p2

    mul-float/2addr p2, v0

    int-to-float p3, p3

    mul-float/2addr p3, v0

    invoke-virtual {p1, v2, v2, p2, p3}, Landroid/graphics/RectF;->set(FFFF)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lpr0;->s()Landroid/graphics/Bitmap;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p2

    int-to-float p2, p2

    mul-float/2addr p2, v0

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p3

    int-to-float p3, p3

    mul-float/2addr p3, v0

    invoke-virtual {p1, v2, v2, p2, p3}, Landroid/graphics/RectF;->set(FFFF)V

    goto :goto_0

    :cond_1
    int-to-float p2, p2

    mul-float/2addr p2, v0

    int-to-float p3, p3

    mul-float/2addr p3, v0

    invoke-virtual {p1, v2, v2, p2, p3}, Landroid/graphics/RectF;->set(FFFF)V

    :goto_0
    iget-object p2, p0, Lym;->n:Landroid/graphics/Matrix;

    invoke-virtual {p2, p1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    :cond_2
    return-void
.end method

.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 2

    invoke-super {p0, p1, p2}, Lym;->g(LHw0;Ljava/lang/Object;)V

    sget-object v0, LNU0;->I:Landroid/graphics/ColorFilter;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_0

    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, Lpr0;->I:Lxl2;

    return-void

    :cond_0
    sget-object v0, LNU0;->L:Landroid/graphics/Bitmap;

    if-ne p2, v0, :cond_1

    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, Lpr0;->J:Lxl2;

    return-void

    :cond_1
    const/4 v0, 0x5

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, Lpr0;->K:LKX;

    if-ne p2, v0, :cond_2

    if-eqz v1, :cond_2

    iget-object p2, v1, LKX;->c:LEz;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_2
    sget-object v0, LNU0;->E:Ljava/lang/Float;

    if-ne p2, v0, :cond_3

    if-eqz v1, :cond_3

    invoke-virtual {v1, p1}, LKX;->c(LHw0;)V

    return-void

    :cond_3
    sget-object v0, LNU0;->F:Ljava/lang/Float;

    if-ne p2, v0, :cond_4

    if-eqz v1, :cond_4

    iget-object p2, v1, LKX;->e:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_4
    sget-object v0, LNU0;->G:Ljava/lang/Float;

    if-ne p2, v0, :cond_5

    if-eqz v1, :cond_5

    iget-object p2, v1, LKX;->f:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_5
    sget-object v0, LNU0;->H:Ljava/lang/Float;

    if-ne p2, v0, :cond_6

    if-eqz v1, :cond_6

    iget-object p2, v1, LKX;->g:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    :cond_6
    return-void
.end method

.method public final k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 8

    invoke-virtual {p0}, Lpr0;->s()Landroid/graphics/Bitmap;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, p0, Lpr0;->H:LLU0;

    if-nez v1, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-static {}, Ljl2;->c()F

    move-result v2

    iget-object v3, p0, Lpr0;->D:LCI0;

    invoke-virtual {v3, p3}, LCI0;->setAlpha(I)V

    iget-object v4, p0, Lpr0;->I:Lxl2;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/ColorFilter;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    :cond_1
    iget-object v4, p0, Lpr0;->K:LKX;

    if-eqz v4, :cond_2

    invoke-virtual {v4, p2, p3}, LKX;->b(Landroid/graphics/Matrix;I)LHX;

    move-result-object p4

    :cond_2
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    iget-object v6, p0, Lpr0;->E:Landroid/graphics/Rect;

    const/4 v7, 0x0

    invoke-virtual {v6, v7, v7, v4, v5}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v4, p0, Lym;->o:LIU0;

    iget-boolean v4, v4, LIU0;->o:Z

    iget-object v5, p0, Lpr0;->F:Landroid/graphics/Rect;

    if-eqz v4, :cond_3

    iget v4, v1, LLU0;->a:I

    int-to-float v4, v4

    mul-float/2addr v4, v2

    float-to-int v4, v4

    iget v1, v1, LLU0;->b:I

    int-to-float v1, v1

    mul-float/2addr v1, v2

    float-to-int v1, v1

    invoke-virtual {v5, v7, v7, v4, v1}, Landroid/graphics/Rect;->set(IIII)V

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    int-to-float v1, v1

    mul-float/2addr v1, v2

    float-to-int v1, v1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v2

    float-to-int v2, v4

    invoke-virtual {v5, v7, v7, v1, v2}, Landroid/graphics/Rect;->set(IIII)V

    :goto_0
    if-eqz p4, :cond_4

    const/4 v7, 0x1

    :cond_4
    if-eqz v7, :cond_7

    iget-object v1, p0, Lpr0;->L:Lrd1;

    if-nez v1, :cond_5

    new-instance v1, Lrd1;

    invoke-direct {v1}, Lrd1;-><init>()V

    iput-object v1, p0, Lpr0;->L:Lrd1;

    :cond_5
    iget-object v1, p0, Lpr0;->M:Ldm;

    if-nez v1, :cond_6

    new-instance v1, Ldm;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, Ldm;-><init>(I)V

    iput-object v1, p0, Lpr0;->M:Ldm;

    :cond_6
    iget-object v1, p0, Lpr0;->M:Ldm;

    const/16 v2, 0xff

    iput v2, v1, Ldm;->b:I

    const/4 v2, 0x0

    iput-object v2, v1, Ldm;->c:Ljava/lang/Object;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LHX;

    invoke-direct {v2, p4}, LHX;-><init>(LHX;)V

    iput-object v2, v1, Ldm;->c:Ljava/lang/Object;

    invoke-virtual {v2, p3}, LHX;->b(I)V

    iget p3, v5, Landroid/graphics/Rect;->left:I

    int-to-float p3, p3

    iget p4, v5, Landroid/graphics/Rect;->top:I

    int-to-float p4, p4

    iget v1, v5, Landroid/graphics/Rect;->right:I

    int-to-float v1, v1

    iget v2, v5, Landroid/graphics/Rect;->bottom:I

    int-to-float v2, v2

    iget-object v4, p0, Lpr0;->G:Landroid/graphics/RectF;

    invoke-virtual {v4, p3, p4, v1, v2}, Landroid/graphics/RectF;->set(FFFF)V

    invoke-virtual {p2, v4}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    iget-object p3, p0, Lpr0;->L:Lrd1;

    iget-object p4, p0, Lpr0;->M:Ldm;

    invoke-virtual {p3, p1, v4, p4}, Lrd1;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Ldm;)Landroid/graphics/Canvas;

    move-result-object p1

    :cond_7
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    invoke-virtual {p1, v0, v6, v5, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    if-eqz v7, :cond_8

    iget-object p2, p0, Lpr0;->L:Lrd1;

    invoke-virtual {p2}, Lrd1;->c()V

    iget-object p2, p0, Lpr0;->L:Lrd1;

    iget p2, p2, Lrd1;->c:I

    const/4 p3, 0x4

    if-ne p2, p3, :cond_8

    goto :goto_1

    :cond_8
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    :cond_9
    :goto_1
    return-void
.end method

.method public final s()Landroid/graphics/Bitmap;
    .locals 15

    iget-object v0, p0, Lpr0;->J:Lxl2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->g:Ljava/lang/String;

    iget-object v1, p0, Lym;->o:LIU0;

    iget-object v2, v1, LIU0;->g:LHS;

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    invoke-virtual {v1}, LIU0;->h()Landroid/content/Context;

    move-result-object v4

    iget-object v2, v2, LHS;->a:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    if-nez v4, :cond_1

    if-nez v2, :cond_3

    goto :goto_0

    :cond_1
    instance-of v5, v2, Landroid/app/Application;

    if-eqz v5, :cond_2

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    :cond_2
    if-ne v4, v2, :cond_3

    goto :goto_0

    :cond_3
    iput-object v3, v1, LIU0;->g:LHS;

    :cond_4
    :goto_0
    iget-object v2, v1, LIU0;->g:LHS;

    if-nez v2, :cond_7

    new-instance v2, LHS;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v4

    iget-object v5, v1, LIU0;->h:Ljava/lang/String;

    iget-object v6, v1, LIU0;->a:LuU0;

    invoke-virtual {v6}, LuU0;->c()Ljava/util/Map;

    move-result-object v6

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v7

    add-int/lit8 v7, v7, -0x1

    invoke-virtual {v5, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0x2f

    if-eq v7, v8, :cond_5

    const-string v7, "/"

    invoke-virtual {v5, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v2, LHS;->b:Ljava/lang/Object;

    goto :goto_1

    :cond_5
    iput-object v5, v2, LHS;->b:Ljava/lang/Object;

    :goto_1
    iput-object v6, v2, LHS;->c:Ljava/lang/Object;

    instance-of v5, v4, Landroid/view/View;

    if-nez v5, :cond_6

    const/4 v4, 0x0

    iput-object v4, v2, LHS;->a:Ljava/lang/Object;

    goto :goto_2

    :cond_6
    check-cast v4, Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    iput-object v4, v2, LHS;->a:Ljava/lang/Object;

    :goto_2
    iput-object v2, v1, LIU0;->g:LHS;

    :cond_7
    iget-object v1, v1, LIU0;->g:LHS;

    if-eqz v1, :cond_b

    iget-object v2, v1, LHS;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const-string v4, "`."

    const-string v5, "Unable to decode image `"

    const-string v6, "` is null."

    const-string v7, "Decoded image `"

    iget-object v8, v1, LHS;->c:Ljava/lang/Object;

    check-cast v8, Ljava/util/Map;

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LLU0;

    if-nez v8, :cond_8

    goto :goto_3

    :cond_8
    iget v9, v8, LLU0;->b:I

    iget v10, v8, LLU0;->a:I

    iget-object v11, v8, LLU0;->f:Landroid/graphics/Bitmap;

    if-eqz v11, :cond_9

    goto/16 :goto_5

    :cond_9
    iget-object v11, v1, LHS;->a:Ljava/lang/Object;

    check-cast v11, Landroid/content/Context;

    if-nez v11, :cond_a

    goto :goto_3

    :cond_a
    iget-object v8, v8, LLU0;->d:Ljava/lang/String;

    new-instance v12, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v12}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    const/4 v13, 0x1

    iput-boolean v13, v12, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    const/16 v14, 0xa0

    iput v14, v12, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    const-string v14, "data:"

    invoke-virtual {v8, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_d

    const-string v14, "base64,"

    invoke-virtual {v8, v14}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v14

    if-lez v14, :cond_d

    const/16 v2, 0x2c

    :try_start_0
    invoke-virtual {v8, v2}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    add-int/2addr v2, v13

    invoke-virtual {v8, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const/4 v8, 0x0

    invoke-static {v2, v8}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    array-length v11, v2

    invoke-static {v2, v8, v11, v12}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    if-nez v2, :cond_c

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LAS0;->b(Ljava/lang/String;)V

    :cond_b
    :goto_3
    move-object v11, v3

    goto/16 :goto_5

    :cond_c
    invoke-static {v10, v9, v2}, Ljl2;->d(IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v11

    sget-object v2, LHS;->f:Ljava/lang/Object;

    monitor-enter v2

    :try_start_2
    iget-object v1, v1, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLU0;

    iput-object v11, v0, LLU0;->f:Landroid/graphics/Bitmap;

    monitor-exit v2

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catch_0
    move-exception v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, LAS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :catch_1
    move-exception v0

    const-string v1, "data URL did not have correct base64 format."

    invoke-static {v1, v0}, LAS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :cond_d
    :try_start_3
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_f

    invoke-virtual {v11}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v11

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v2
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    :try_start_4
    invoke-static {v2, v3, v12}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v2
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_2

    if-nez v2, :cond_e

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LAS0;->b(Ljava/lang/String;)V

    goto :goto_3

    :cond_e
    invoke-static {v10, v9, v2}, Ljl2;->d(IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v11

    sget-object v2, LHS;->f:Ljava/lang/Object;

    monitor-enter v2

    :try_start_5
    iget-object v1, v1, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLU0;

    iput-object v11, v0, LLU0;->f:Landroid/graphics/Bitmap;

    monitor-exit v2

    goto :goto_5

    :catchall_1
    move-exception v0

    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    throw v0

    :catch_2
    move-exception v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, LAS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_3

    :catch_3
    move-exception v0

    goto :goto_4

    :cond_f
    :try_start_6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    :goto_4
    const-string v1, "Unable to open asset."

    invoke-static {v1, v0}, LAS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_3

    :goto_5
    if-eqz v11, :cond_10

    return-object v11

    :cond_10
    iget-object v0, p0, Lpr0;->H:LLU0;

    if-eqz v0, :cond_11

    iget-object v0, v0, LLU0;->f:Landroid/graphics/Bitmap;

    return-object v0

    :cond_11
    return-object v3
.end method
