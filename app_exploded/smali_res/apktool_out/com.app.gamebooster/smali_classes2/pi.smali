.class public final Lpi;
.super Lmo1;
.source "SourceFile"


# instance fields
.field public final a:LIo;

.field public final b:LT41;


# direct methods
.method public constructor <init>(LIo;LT41;)V
    .locals 1

    const-string v0, "closeableReferenceFactory"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpi;->a:LIo;

    iput-object p2, p0, Lpi;->b:LT41;

    return-void
.end method


# virtual methods
.method public final a(IILandroid/graphics/Bitmap$Config;)LAN;
    .locals 5

    const-string v0, "bitmapConfig"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p2, p3}, LNo;->c(IILandroid/graphics/Bitmap$Config;)I

    move-result v0

    iget-object v1, p0, Lpi;->a:LIo;

    invoke-interface {v1, v0}, Llq1;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    move-result v2

    mul-int v3, p1, p2

    invoke-static {p3}, LNo;->b(Landroid/graphics/Bitmap$Config;)I

    move-result v4

    mul-int/2addr v4, v3

    if-lt v2, v4, :cond_0

    invoke-virtual {v0, p1, p2, p3}, Landroid/graphics/Bitmap;->reconfigure(IILandroid/graphics/Bitmap$Config;)V

    iget-object p1, p0, Lpi;->b:LT41;

    iget-object p1, p1, LT41;->b:Ljava/lang/Object;

    check-cast p1, LO5;

    invoke-static {v0, v1, p1}, LAN;->G(Ljava/lang/Object;LYH1;LXy;)LAN;

    move-result-object p1

    const-string p2, "create(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Check failed."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
