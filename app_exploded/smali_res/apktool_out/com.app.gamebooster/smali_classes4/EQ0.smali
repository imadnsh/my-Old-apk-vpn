.class public final LEQ0;
.super Lu02;
.source "SourceFile"


# instance fields
.field public final synthetic f:Lys1;

.field public final synthetic g:Lvs1;

.field public final synthetic h:LIr0;

.field public final synthetic i:Landroid/os/CancellationSignal;

.field public final synthetic j:LFQ0;


# direct methods
.method public constructor <init>(LFQ0;Ljm;Lys1;Lvs1;Lys1;Lvs1;LIr0;Landroid/os/CancellationSignal;)V
    .locals 0

    iput-object p1, p0, LEQ0;->j:LFQ0;

    iput-object p5, p0, LEQ0;->f:Lys1;

    iput-object p6, p0, LEQ0;->g:Lvs1;

    iput-object p7, p0, LEQ0;->h:LIr0;

    iput-object p8, p0, LEQ0;->i:Landroid/os/CancellationSignal;

    const-string p1, "LocalThumbnailBitmapSdk29Producer"

    invoke-direct {p0, p2, p3, p4, p1}, Lu02;-><init>(Ljm;Lys1;Lvs1;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LAN;

    invoke-static {p1}, LAN;->h(LAN;)V

    return-void
.end method

.method public final c(Ljava/lang/Object;)Ljava/util/Map;
    .locals 1

    check-cast p1, LAN;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    const-string v0, "createdThumbnail"

    invoke-static {v0, p1}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public final d()Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, LEQ0;->j:LFQ0;

    iget-object v0, v0, LFQ0;->c:Landroid/content/ContentResolver;

    new-instance v1, Landroid/util/Size;

    iget-object v2, p0, LEQ0;->h:LIr0;

    iget-object v3, v2, LIr0;->h:LFH1;

    const/16 v4, 0x800

    if-eqz v3, :cond_0

    iget v5, v3, LFH1;->a:I

    goto :goto_0

    :cond_0
    move v5, v4

    :goto_0
    iget-object v2, v2, LIr0;->b:Landroid/net/Uri;

    if-eqz v3, :cond_1

    iget v4, v3, LFH1;->b:I

    :cond_1
    invoke-direct {v1, v5, v4}, Landroid/util/Size;-><init>(II)V

    const/4 v3, 0x0

    :try_start_0
    invoke-static {v0, v2}, LCk2;->a(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-object v4, v3

    :goto_1
    iget-object v5, p0, LEQ0;->i:Landroid/os/CancellationSignal;

    if-eqz v4, :cond_4

    invoke-static {v4}, LKY0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    if-eqz v6, :cond_2

    const-string v8, "video/"

    invoke-static {v6, v8, v7}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v7

    :cond_2
    if-eqz v7, :cond_3

    new-instance v6, Ljava/io/File;

    invoke-direct {v6, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v6, v1, v5}, Lyi0;->b(Ljava/io/File;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;

    move-result-object v4

    goto :goto_2

    :cond_3
    new-instance v6, Ljava/io/File;

    invoke-direct {v6, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v6, v1, v5}, Lyi0;->r(Ljava/io/File;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;

    move-result-object v4

    goto :goto_2

    :cond_4
    move-object v4, v3

    :goto_2
    if-nez v4, :cond_5

    invoke-static {v0, v2, v1, v5}, Lyi0;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;

    move-result-object v4

    :cond_5
    if-nez v4, :cond_6

    goto :goto_3

    :cond_6
    invoke-static {}, La91;->l()La91;

    move-result-object v0

    sget-object v1, Lts0;->d:Lts0;

    sget v2, LBN;->i:I

    new-instance v2, LBN;

    invoke-direct {v2, v4, v0, v1}, LBN;-><init>(Landroid/graphics/Bitmap;LYH1;LMv1;)V

    iget-object v0, p0, LEQ0;->g:Lvs1;

    check-cast v0, LDm;

    const-string v1, "thumbnail"

    const-string v3, "image_format"

    invoke-virtual {v0, v1, v3}, LDm;->h(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LDm;->f:Ljava/util/HashMap;

    invoke-virtual {v2, v0}, Lim;->c(Ljava/util/Map;)V

    invoke-static {v2}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object v3

    :goto_3
    return-object v3
.end method

.method public final e()V
    .locals 1

    invoke-super {p0}, Lu02;->e()V

    iget-object v0, p0, LEQ0;->i:Landroid/os/CancellationSignal;

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    return-void
.end method

.method public final f(Ljava/lang/Exception;)V
    .locals 3

    invoke-super {p0, p1}, Lu02;->f(Ljava/lang/Exception;)V

    const-string p1, "LocalThumbnailBitmapSdk29Producer"

    const/4 v0, 0x0

    iget-object v1, p0, LEQ0;->f:Lys1;

    iget-object v2, p0, LEQ0;->g:Lvs1;

    invoke-interface {v1, v2, p1, v0}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string p1, "thumbnail_bitmap"

    check-cast v2, LDm;

    const-string v0, "local"

    invoke-virtual {v2, v0, p1}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final g(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, LAN;

    invoke-super {p0, p1}, Lu02;->g(Ljava/lang/Object;)V

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, LEQ0;->f:Lys1;

    iget-object v1, p0, LEQ0;->g:Lvs1;

    const-string v2, "LocalThumbnailBitmapSdk29Producer"

    invoke-interface {v0, v1, v2, p1}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string p1, "thumbnail_bitmap"

    check-cast v1, LDm;

    const-string v0, "local"

    invoke-virtual {v1, v0, p1}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
