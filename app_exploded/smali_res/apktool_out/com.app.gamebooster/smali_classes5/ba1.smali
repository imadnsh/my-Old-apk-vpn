.class public final Lba1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBn0;


# instance fields
.field public final a:LWl0;

.field public final b:LHn0;

.field public final c:Ljp0;

.field public final d:LAn0;


# direct methods
.method public constructor <init>(LWl0;LHn0;Ljp0;LAn0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationLimitManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_summaryNotificationDisplayer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationDisplayBuilder"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lba1;->a:LWl0;

    iput-object p2, p0, Lba1;->b:LHn0;

    iput-object p3, p0, Lba1;->c:Ljp0;

    iput-object p4, p0, Lba1;->d:LAn0;

    return-void
.end method


# virtual methods
.method public final a(Lorg/json/JSONObject;LV91;)V
    .locals 12

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Cannot use background images in notifications for device on version: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LPS0;->f(Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v0, "bg_img"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_a

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v0, "img"

    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    :goto_0
    move-object v0, v1

    goto/16 :goto_6

    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    move v6, v2

    move v7, v6

    :goto_1
    if-gt v6, v4, :cond_7

    if-nez v7, :cond_2

    move v8, v6

    goto :goto_2

    :cond_2
    move v8, v4

    :goto_2
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    const/16 v9, 0x20

    invoke-static {v8, v9}, Lbz0;->u(II)I

    move-result v8

    if-gtz v8, :cond_3

    move v8, v5

    goto :goto_3

    :cond_3
    move v8, v2

    :goto_3
    if-nez v7, :cond_5

    if-nez v8, :cond_4

    move v7, v5

    goto :goto_1

    :cond_4
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_5
    if-nez v8, :cond_6

    goto :goto_4

    :cond_6
    add-int/lit8 v4, v4, -0x1

    goto :goto_1

    :cond_7
    :goto_4
    add-int/2addr v4, v5

    invoke-virtual {v0, v6, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "http://"

    invoke-static {v4, v5, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-nez v5, :cond_9

    const-string v5, "https://"

    invoke-static {v4, v5, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {p0, v0}, Lba1;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    goto :goto_6

    :cond_9
    :goto_5
    :try_start_0
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    const-string v4, "Could not download image!"

    invoke-static {v4, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :goto_6
    move-object v5, v3

    goto :goto_7

    :cond_a
    move-object v0, v1

    move-object v5, v0

    :goto_7
    if-nez v0, :cond_b

    const-string v0, "onesignal_bgimage_default_image"

    invoke-virtual {p0, v0}, Lba1;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    :cond_b
    if-eqz v0, :cond_f

    new-instance v4, Landroid/widget/RemoteViews;

    invoke-virtual {p0}, Lba1;->d()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const v6, 0x7f0d02ef

    invoke-direct {v4, v3, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    iget-object v3, p0, Lba1;->d:LAn0;

    check-cast v3, LZ91;

    invoke-virtual {v3, p1}, LZ91;->n(Lorg/json/JSONObject;)Ljava/lang/CharSequence;

    move-result-object v3

    const v6, 0x7f0a027a

    invoke-virtual {v4, v6, v3}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    const-string v3, "alert"

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const v3, 0x7f0a0279

    invoke-virtual {v4, v3, p1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    const-string v7, "tc"

    const-string v8, "onesignal_bgimage_notif_title_color"

    move-object v3, p0

    invoke-virtual/range {v3 .. v8}, Lba1;->f(Landroid/widget/RemoteViews;Lorg/json/JSONObject;ILjava/lang/String;Ljava/lang/String;)V

    const-string v7, "bc"

    const-string v8, "onesignal_bgimage_notif_body_color"

    const v6, 0x7f0a0279

    invoke-virtual/range {v3 .. v8}, Lba1;->f(Landroid/widget/RemoteViews;Lorg/json/JSONObject;ILjava/lang/String;Ljava/lang/String;)V

    if-eqz v5, :cond_c

    const-string p1, "img_align"

    invoke-virtual {v5, p1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-virtual {v5, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_8

    :cond_c
    invoke-virtual {p0}, Lba1;->c()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, v3, Lba1;->a:LWl0;

    check-cast v5, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v5, v5, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    const-string v6, "onesignal_bgimage_notif_image_align"

    const-string v7, "string"

    invoke-virtual {p1, v6, v7, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_d

    invoke-virtual {p0}, Lba1;->c()Landroid/content/res/Resources;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_8

    :cond_d
    move-object p1, v1

    :goto_8
    const-string v5, "right"

    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    const v5, 0x7f0a0276

    if-eqz p1, :cond_e

    const/4 v10, 0x0

    const/4 v11, 0x0

    const v7, 0x7f0a0277

    const/16 v8, -0x1388

    const/4 v9, 0x0

    move-object v6, v4

    invoke-virtual/range {v6 .. v11}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    const p1, 0x7f0a0278

    invoke-virtual {v4, p1, v0}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    invoke-virtual {v4, p1, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    const/16 p1, 0x8

    invoke-virtual {v4, v5, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    goto :goto_9

    :cond_e
    invoke-virtual {v4, v5, v0}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    :goto_9
    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p1, p2, LV91;->w:Landroid/app/Notification;

    iput-object v4, p1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    invoke-virtual {p2, v1}, LV91;->f(LW91;)V

    goto :goto_a

    :cond_f
    move-object v3, p0

    :goto_a
    return-void
.end method

.method public final b(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 7

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Lba1;->d()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    :try_start_1
    const-string v2, ".png"

    const-string v3, ".webp"

    const-string v4, ".jpg"

    const-string v5, ".gif"

    const-string v6, ".bmp"

    filled-new-array {v2, v3, v4, v5, v6}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-virtual {p0}, Lba1;->d()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v3

    invoke-static {v3}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    if-eqz v1, :cond_1

    return-object v1

    :cond_2
    :try_start_3
    invoke-virtual {p0, p1}, Lba1;->e(Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Lba1;->c()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    return-object p1

    :catchall_2
    :cond_3
    return-object v0
.end method

.method public final c()Landroid/content/res/Resources;
    .locals 1

    iget-object v0, p0, Lba1;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    return-object v0
.end method

.method public final d()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lba1;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final e(Ljava/lang/String;)I
    .locals 7

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-gt v3, v0, :cond_5

    if-nez v4, :cond_0

    move v5, v3

    goto :goto_1

    :cond_0
    move v5, v0

    :goto_1
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x20

    invoke-static {v5, v6}, Lbz0;->u(II)I

    move-result v5

    if-gtz v5, :cond_1

    move v5, v1

    goto :goto_2

    :cond_1
    move v5, v2

    :goto_2
    if-nez v4, :cond_3

    if-nez v5, :cond_2

    move v4, v1

    goto :goto_0

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_5
    :goto_3
    add-int/2addr v0, v1

    invoke-virtual {p1, v3, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/onesignal/common/AndroidUtils;->g(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p0}, Lba1;->c()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p0, Lba1;->a:LWl0;

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v3, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "drawable"

    invoke-virtual {v1, v0, v4, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_7

    return v0

    :cond_7
    :try_start_0
    const-class v0, Landroid/R$drawable;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p1

    :catchall_0
    :goto_4
    return v2
.end method

.method public final f(Landroid/widget/RemoteViews;Lorg/json/JSONObject;ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    if-eqz p2, :cond_0

    :try_start_0
    invoke-virtual {p2, p4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/math/BigInteger;

    invoke-virtual {p2, p4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/16 p4, 0x10

    invoke-direct {v0, p2, p4}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0}, Ljava/math/BigInteger;->intValue()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p1, p3, p2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lba1;->c()Landroid/content/res/Resources;

    move-result-object p2

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p4, p0, Lba1;->a:LWl0;

    check-cast p4, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p4, p4, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p4

    const-string v0, "color"

    invoke-virtual {p2, p5, v0, p4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {p0}, Lba1;->d()Landroid/content/Context;

    move-result-object p4

    invoke-virtual {p4, p2}, Landroid/content/Context;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p3, p2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final g(Lda1;LAF;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    instance-of v3, v0, Laa1;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, Laa1;

    iget v4, v3, Laa1;->q:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Laa1;->q:I

    :goto_0
    move-object v9, v3

    goto :goto_1

    :cond_0
    new-instance v3, Laa1;

    invoke-direct {v3, v1, v0}, Laa1;-><init>(Lba1;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v9, Laa1;->o:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v9, Laa1;->q:I

    const-string v5, "grp"

    const-string v6, "build(...)"

    const/4 v7, 0x3

    const-string v8, "os_group_undefined"

    const/4 v10, 0x2

    const/4 v11, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v11, :cond_3

    if-eq v4, v10, :cond_2

    if-ne v4, v7, :cond_1

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_2
    iget v2, v9, Laa1;->n:I

    iget-object v3, v9, Laa1;->h:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification;

    iget-object v4, v9, Laa1;->g:Ljava/lang/Object;

    check-cast v4, LZ91$a;

    iget-object v5, v9, Laa1;->f:Lba1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_d

    :cond_3
    iget v2, v9, Laa1;->n:I

    iget-object v4, v9, Laa1;->m:LV91;

    iget-object v13, v9, Laa1;->l:LZ91$a;

    iget-object v14, v9, Laa1;->k:Ljava/util/ArrayList;

    iget-object v15, v9, Laa1;->j:LMx0;

    iget-object v10, v9, Laa1;->i:Ljava/lang/String;

    iget-object v12, v9, Laa1;->h:Ljava/lang/Object;

    check-cast v12, Lorg/json/JSONObject;

    iget-object v11, v9, Laa1;->g:Ljava/lang/Object;

    check-cast v11, Lda1;

    iget-object v7, v9, Laa1;->f:Lba1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move-object v0, v10

    move-object v10, v7

    move-object v7, v0

    move v0, v2

    move-object/from16 v17, v8

    move-object v2, v11

    goto/16 :goto_c

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lda1;->a()I

    move-result v21

    iget-object v4, v2, Lda1;->a:Lorg/json/JSONObject;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, v4}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v0

    new-instance v7, LMx0;

    invoke-virtual {v1}, Lba1;->d()Landroid/content/Context;

    move-result-object v10

    invoke-direct {v7, v10}, LMx0;-><init>(Landroid/content/Context;)V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    sget-object v10, Lta1;->a:Lta1;

    invoke-virtual {v1}, Lba1;->d()Landroid/content/Context;

    move-result-object v11

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v11}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v10

    array-length v11, v10

    const/4 v13, 0x0

    :goto_3
    if-ge v13, v11, :cond_8

    aget-object v15, v10, v13

    invoke-virtual {v15}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object v17

    invoke-static {v15}, Lta1;->g(Landroid/service/notification/StatusBarNotification;)Z

    move-result v18

    invoke-virtual/range {v17 .. v17}, Landroid/app/Notification;->getGroup()Ljava/lang/String;

    move-result-object v19

    if-eqz v19, :cond_6

    invoke-virtual/range {v17 .. v17}, Landroid/app/Notification;->getGroup()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_5

    goto :goto_4

    :cond_5
    const/4 v12, 0x0

    goto :goto_5

    :cond_6
    :goto_4
    const/4 v12, 0x1

    :goto_5
    if-nez v18, :cond_7

    if-eqz v12, :cond_7

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_8
    if-nez v0, :cond_a

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v11, 0x3

    if-lt v10, v11, :cond_a

    sget-object v0, Lta1;->a:Lta1;

    invoke-virtual {v1}, Lba1;->d()Landroid/content/Context;

    move-result-object v10

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/service/notification/StatusBarNotification;

    invoke-virtual {v11}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object v12

    invoke-static {v10, v12}, Landroid/app/Notification$Builder;->recoverBuilder(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    move-result-object v12

    const-string v13, "recoverBuilder(...)"

    invoke-static {v12, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12, v8}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v12

    const/4 v13, 0x1

    invoke-virtual {v12, v13}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v12

    invoke-virtual {v12}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object v12

    invoke-static {v12, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v13, LRa1;

    invoke-direct {v13, v10}, LRa1;-><init>(Landroid/content/Context;)V

    invoke-virtual {v11}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v11

    invoke-virtual {v13, v11, v12}, LRa1;->a(ILandroid/app/Notification;)V

    goto :goto_6

    :cond_9
    move-object v10, v8

    goto :goto_7

    :cond_a
    move-object v10, v0

    :goto_7
    iget-object v0, v1, Lba1;->d:LAn0;

    check-cast v0, LZ91;

    invoke-virtual {v0, v2}, LZ91;->d(Lda1;)LZ91$a;

    move-result-object v11

    iget-object v12, v11, LZ91$a;->a:LV91;

    const/16 v22, 0x0

    move-object/from16 v17, v0

    move-object/from16 v18, v4

    move-object/from16 v19, v7

    move-object/from16 v20, v12

    invoke-virtual/range {v17 .. v22}, LZ91;->a(Lorg/json/JSONObject;LMx0;LV91;ILjava/lang/String;)V

    move-object/from16 v12, v18

    move-object/from16 v15, v19

    move-object/from16 v4, v20

    move/from16 v7, v21

    :try_start_0
    invoke-virtual {v1, v12, v4}, Lba1;->a(Lorg/json/JSONObject;LV91;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_8

    :catchall_0
    move-exception v0

    const-string v13, "Could not set background notification image!"

    invoke-static {v13, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_8
    iget-object v0, v2, Lda1;->b:LH91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-boolean v0, v2, Lda1;->c:Z

    if-eqz v0, :cond_d

    iget-object v0, v11, LZ91$a;->c:Ljava/lang/String;

    if-eqz v0, :cond_b

    new-instance v13, Ljava/lang/StringBuilder;

    move-object/from16 v17, v8

    const-string v8, "Restoring notification "

    invoke-direct {v13, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v8, " on channel "

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, LPS0;->f(Ljava/lang/String;)V

    if-eqz v4, :cond_c

    iput-object v0, v4, LV91;->t:Ljava/lang/String;

    goto :goto_9

    :cond_b
    move-object/from16 v17, v8

    :cond_c
    :goto_9
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v0, 0x8

    const/4 v13, 0x1

    invoke-virtual {v4, v0, v13}, LV91;->d(IZ)V

    const/4 v8, 0x0

    invoke-virtual {v4, v8}, LV91;->c(I)V

    const/4 v8, 0x0

    invoke-virtual {v4, v8}, LV91;->e(Landroid/net/Uri;)V

    iget-object v0, v4, LV91;->w:Landroid/app/Notification;

    iput-object v8, v0, Landroid/app/Notification;->vibrate:[J

    invoke-static {v8}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v13

    iput-object v13, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    goto :goto_a

    :cond_d
    move-object/from16 v17, v8

    :goto_a
    if-nez v10, :cond_e

    const/4 v0, 0x1

    goto :goto_b

    :cond_e
    const/4 v0, 0x2

    :goto_b
    iput-object v1, v9, Laa1;->f:Lba1;

    iput-object v2, v9, Laa1;->g:Ljava/lang/Object;

    iput-object v12, v9, Laa1;->h:Ljava/lang/Object;

    iput-object v10, v9, Laa1;->i:Ljava/lang/String;

    iput-object v15, v9, Laa1;->j:LMx0;

    iput-object v14, v9, Laa1;->k:Ljava/util/ArrayList;

    iput-object v11, v9, Laa1;->l:LZ91$a;

    iput-object v4, v9, Laa1;->m:LV91;

    iput v7, v9, Laa1;->n:I

    const/4 v13, 0x1

    iput v13, v9, Laa1;->q:I

    iget-object v8, v1, Lba1;->b:LHn0;

    check-cast v8, LMa1;

    invoke-virtual {v8, v0, v9}, LMa1;->a(ILAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_f

    move-object v2, v3

    goto/16 :goto_e

    :cond_f
    move v0, v7

    move-object v7, v10

    move-object v13, v11

    move-object v10, v1

    :goto_c
    const-string v11, "putExtra(...)"

    const-string v8, "onesignalData"

    if-eqz v7, :cond_12

    iget-object v1, v10, Lba1;->c:Ljp0;

    move-object/from16 v18, v1

    move-object/from16 v1, v18

    check-cast v1, Lj32;

    move-object/from16 v19, v14

    const-string v14, "intentGenerator"

    invoke-static {v15, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "gcmBundle"

    invoke-static {v12, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v14, Ljava/security/SecureRandom;

    invoke-direct {v14}, Ljava/security/SecureRandom;-><init>()V

    move-object/from16 v20, v12

    invoke-virtual {v14}, Ljava/util/Random;->nextInt()I

    move-result v12

    move-object/from16 v21, v14

    invoke-virtual {v15, v0}, LMx0;->a(I)Landroid/content/Intent;

    move-result-object v14

    move-object/from16 v22, v3

    invoke-virtual/range {v20 .. v20}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v14, v8, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    invoke-static {v3, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, v15, LMx0;->a:Landroid/content/Context;

    const/high16 v14, 0xc000000

    invoke-static {v8, v12, v3, v14}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v3

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v3, v4, LV91;->g:Landroid/app/PendingIntent;

    iget-object v1, v1, Lj32;->c:LAn0;

    invoke-virtual/range {v21 .. v21}, Ljava/util/Random;->nextInt()I

    move-result v3

    check-cast v1, LZ91;

    invoke-virtual {v1, v0}, LZ91;->k(I)Landroid/content/Intent;

    move-result-object v8

    invoke-virtual {v8, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    invoke-static {v5, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v3, v5}, LZ91;->l(ILandroid/content/Intent;)Landroid/app/PendingIntent;

    move-result-object v1

    iget-object v3, v4, LV91;->w:Landroid/app/Notification;

    iput-object v1, v3, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    iput-object v7, v4, LV91;->m:Ljava/lang/String;

    const/4 v1, 0x2

    :try_start_1
    iput v1, v4, LV91;->u:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-object/from16 v1, v18

    check-cast v1, Lj32;

    const-string v3, "notificationJob"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, LV91;->a()Landroid/app/Notification;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v4, v17

    invoke-virtual {v7, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-virtual/range {v19 .. v19}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/16 v16, 0x1

    add-int/lit8 v7, v4, 0x1

    iput-object v10, v9, Laa1;->f:Lba1;

    iput-object v13, v9, Laa1;->g:Ljava/lang/Object;

    iput-object v3, v9, Laa1;->h:Ljava/lang/Object;

    const/4 v8, 0x0

    iput-object v8, v9, Laa1;->i:Ljava/lang/String;

    iput-object v8, v9, Laa1;->j:LMx0;

    iput-object v8, v9, Laa1;->k:Ljava/util/ArrayList;

    iput-object v8, v9, Laa1;->l:LZ91$a;

    iput-object v8, v9, Laa1;->m:LV91;

    iput v0, v9, Laa1;->n:I

    const/4 v4, 0x2

    iput v4, v9, Laa1;->q:I

    const/4 v8, 0x2

    move-object v4, v1

    move-object v5, v2

    move-object v6, v15

    invoke-virtual/range {v4 .. v9}, Lj32;->a(Lda1;LMx0;IILAF;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v22

    if-ne v1, v2, :cond_10

    goto :goto_e

    :cond_10
    move v2, v0

    move-object v5, v10

    move-object v4, v13

    :goto_d
    move v0, v2

    move-object v13, v4

    move-object v10, v5

    goto :goto_f

    :cond_11
    move-object v4, v1

    move-object v5, v2

    move-object/from16 v2, v22

    iput-object v10, v9, Laa1;->f:Lba1;

    iput-object v13, v9, Laa1;->g:Ljava/lang/Object;

    iput-object v3, v9, Laa1;->h:Ljava/lang/Object;

    const/4 v8, 0x0

    iput-object v8, v9, Laa1;->i:Ljava/lang/String;

    iput-object v8, v9, Laa1;->j:LMx0;

    iput-object v8, v9, Laa1;->k:Ljava/util/ArrayList;

    iput-object v8, v9, Laa1;->l:LZ91$a;

    iput-object v8, v9, Laa1;->m:LV91;

    iput v0, v9, Laa1;->n:I

    const/4 v11, 0x3

    iput v11, v9, Laa1;->q:I

    const/4 v1, 0x2

    invoke-virtual {v4, v5, v13, v1, v9}, Lj32;->b(Lda1;LZ91$a;ILAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_10

    :goto_e
    return-object v2

    :cond_12
    move-object/from16 v20, v12

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/security/SecureRandom;

    invoke-direct {v1}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextInt()I

    move-result v2

    invoke-virtual {v15, v0}, LMx0;->a(I)Landroid/content/Intent;

    move-result-object v3

    invoke-virtual/range {v20 .. v20}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v8, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    invoke-static {v3, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v15, LMx0;->a:Landroid/content/Context;

    const/high16 v14, 0xc000000

    invoke-static {v5, v2, v3, v14}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v2

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v2, v4, LV91;->g:Landroid/app/PendingIntent;

    iget-object v2, v10, Lba1;->d:LAn0;

    invoke-virtual {v1}, Ljava/util/Random;->nextInt()I

    move-result v1

    check-cast v2, LZ91;

    invoke-virtual {v2, v0}, LZ91;->k(I)Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, LZ91;->l(ILandroid/content/Intent;)Landroid/app/PendingIntent;

    move-result-object v1

    iget-object v2, v4, LV91;->w:Landroid/app/Notification;

    iput-object v1, v2, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v4}, LV91;->a()Landroid/app/Notification;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_f
    iget-object v1, v10, Lba1;->d:LAn0;

    check-cast v1, LZ91;

    invoke-virtual {v1, v13, v3}, LZ91;->b(LZ91$a;Landroid/app/Notification;)V

    invoke-virtual {v10}, Lba1;->d()Landroid/content/Context;

    move-result-object v1

    new-instance v2, LRa1;

    invoke-direct {v2, v1}, LRa1;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v0, v3}, LRa1;->a(ILandroid/app/Notification;)V

    sget-object v0, Lta1;->a:Lta1;

    invoke-virtual {v10}, Lba1;->d()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v3}, Landroid/app/Notification;->getChannelId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v2}, Lta1;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
