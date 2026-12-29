.class public Lcom/facebook/imagepipeline/platform/KitKatPurgeableDecoder;
.super Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x13
.end annotation

.annotation build LmV;
.end annotation


# direct methods
.method public constructor <init>(LV80;)V
    .locals 0
    .annotation build LmV;
    .end annotation

    invoke-direct {p0}, Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(LAN;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    .locals 0

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LjZ0;

    invoke-virtual {p1}, LjZ0;->p()I

    const/4 p1, 0x0

    throw p1
.end method

.method public final c(LAN;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    .locals 0

    invoke-static {p2, p1}, Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder;->d(ILAN;)Z

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LjZ0;

    invoke-virtual {p1}, LjZ0;->p()I

    move-result p1

    if-gt p2, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    const/4 p1, 0x0

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method
