.class public final Ln52;
.super Lnm;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lh52;

.field public final synthetic c:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lh52;Landroid/net/Uri;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln52;->a:Landroid/content/Context;

    iput-object p2, p0, Ln52;->b:Lh52;

    iput-object p3, p0, Ln52;->c:Landroid/net/Uri;

    return-void
.end method


# virtual methods
.method public final d(LNJ;)V
    .locals 2

    iget-object v0, p0, Ln52;->c:Landroid/net/Uri;

    const-string v1, "Error loading image: "

    invoke-static {v0, v1}, LMm1;->n(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    check-cast p1, Lt0;

    invoke-virtual {p1}, Lt0;->c()Ljava/lang/Throwable;

    move-result-object p1

    const-string v1, "[RNScreens]"

    invoke-static {v1, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method public final e(Lt0;)V
    .locals 3

    invoke-virtual {p1}, Lt0;->f()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LNJ;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LAN;

    if-nez p1, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVy;

    instance-of v1, v0, LYy;

    if-eqz v1, :cond_2

    check-cast v0, LYy;

    check-cast v0, LBN;

    iget-object v0, v0, LBN;->e:Landroid/graphics/Bitmap;

    const-string v1, "getUnderlyingBitmap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Ln52;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "getResources(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v2, v1, v0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    iget-object v0, p0, Ln52;->b:Lh52;

    invoke-virtual {v0, v2}, Lh52;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    invoke-virtual {p1}, LAN;->close()V

    return-void
.end method
