.class public final LyQ0;
.super Lu02;
.source "SourceFile"


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lys1;

.field public final synthetic h:Lvs1;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lus1;


# direct methods
.method public constructor <init>(LFQ0;Ljm;Lys1;Lvs1;Lys1;Lvs1;LIr0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LyQ0;->f:I

    .line 3
    iput-object p1, p0, LyQ0;->j:Lus1;

    iput-object p5, p0, LyQ0;->g:Lys1;

    iput-object p6, p0, LyQ0;->h:Lvs1;

    iput-object p7, p0, LyQ0;->i:Ljava/lang/Object;

    const-string p1, "VideoThumbnailProducer"

    invoke-direct {p0, p2, p3, p4, p1}, Lu02;-><init>(Ljm;Lys1;Lvs1;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljm;Lys1;Lvs1;LW92;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LyQ0;->f:I

    iput-object p1, p0, LyQ0;->i:Ljava/lang/Object;

    iput-object p2, p0, LyQ0;->g:Lys1;

    iput-object p3, p0, LyQ0;->h:Lvs1;

    iput-object p4, p0, LyQ0;->j:Lus1;

    .line 1
    const-string p4, "BackgroundThreadHandoffProducer"

    invoke-direct {p0, p1, p2, p3, p4}, Lu02;-><init>(Ljm;Lys1;Lvs1;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LzQ0;Ljm;Lys1;Lvs1;Ljava/lang/String;LIr0;Lys1;Lvs1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LyQ0;->f:I

    .line 2
    iput-object p1, p0, LyQ0;->j:Lus1;

    iput-object p6, p0, LyQ0;->i:Ljava/lang/Object;

    iput-object p7, p0, LyQ0;->g:Lys1;

    iput-object p8, p0, LyQ0;->h:Lvs1;

    invoke-direct {p0, p2, p3, p4, p5}, Lu02;-><init>(Ljm;Lys1;Lvs1;Ljava/lang/String;)V

    return-void
.end method

.method private final h(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LyQ0;->f:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    check-cast p1, LAN;

    invoke-static {p1}, LAN;->h(LAN;)V

    return-void

    :pswitch_1
    check-cast p1, LF00;

    invoke-static {p1}, LF00;->e(LF00;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(Ljava/lang/Object;)Ljava/util/Map;
    .locals 1

    iget v0, p0, LyQ0;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Lu02;->c(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object p1

    return-object p1

    :pswitch_0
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

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final d()Ljava/lang/Object;
    .locals 10

    iget v0, p0, LyQ0;->f:I

    const/4 v1, 0x1

    iget-object v2, p0, LyQ0;->i:Ljava/lang/Object;

    iget-object v3, p0, LyQ0;->j:Lus1;

    iget-object v4, p0, LyQ0;->h:Lvs1;

    const/4 v5, 0x0

    packed-switch v0, :pswitch_data_0

    return-object v5

    :pswitch_0
    check-cast v3, LFQ0;

    iget-object v0, v3, LFQ0;->c:Landroid/content/ContentResolver;

    check-cast v2, LIr0;

    :try_start_0
    iget-object v3, v2, LIr0;->b:Landroid/net/Uri;

    invoke-static {v0, v3}, LCk2;->a(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v3, v5

    :goto_0
    if-eqz v3, :cond_4

    iget-object v6, v2, LIr0;->h:LFH1;

    const/16 v7, 0x800

    if-eqz v6, :cond_0

    iget v8, v6, LFH1;->a:I

    goto :goto_1

    :cond_0
    move v8, v7

    :goto_1
    const/16 v9, 0x60

    if-gt v8, v9, :cond_3

    if-eqz v6, :cond_1

    iget v7, v6, LFH1;->b:I

    :cond_1
    if-le v7, v9, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x3

    :cond_3
    :goto_2
    invoke-static {v3, v1}, Landroid/media/ThumbnailUtils;->createVideoThumbnail(Ljava/lang/String;I)Landroid/graphics/Bitmap;

    move-result-object v1

    goto :goto_3

    :cond_4
    move-object v1, v5

    :goto_3
    if-nez v1, :cond_7

    iget-object v1, v2, LIr0;->b:Landroid/net/Uri;

    :try_start_1
    const-string v2, "r"

    invoke-virtual {v0, v1, v2}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Landroid/media/MediaMetadataRetriever;

    invoke-direct {v1}, Landroid/media/MediaMetadataRetriever;-><init>()V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/io/FileDescriptor;)V

    const-wide/16 v2, -0x1

    invoke-virtual {v1, v2, v3}, Landroid/media/MediaMetadataRetriever;->getFrameAtTime(J)Landroid/graphics/Bitmap;

    move-result-object v0
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v1}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    :catch_1
    :goto_4
    move-object v1, v0

    goto :goto_7

    :catchall_0
    move-exception v0

    move-object v5, v1

    goto :goto_5

    :catchall_1
    move-exception v0

    goto :goto_5

    :catch_2
    move-object v1, v5

    goto :goto_6

    :goto_5
    if-eqz v5, :cond_5

    :try_start_4
    invoke-virtual {v5}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    :catch_3
    :cond_5
    throw v0

    :catch_4
    :goto_6
    if-eqz v1, :cond_6

    :try_start_5
    invoke-virtual {v1}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :cond_6
    move-object v0, v5

    goto :goto_4

    :cond_7
    :goto_7
    if-nez v1, :cond_8

    goto :goto_8

    :cond_8
    invoke-static {}, La91;->l()La91;

    move-result-object v0

    sget-object v2, Lts0;->d:Lts0;

    sget v3, LBN;->i:I

    new-instance v3, LBN;

    invoke-direct {v3, v1, v0, v2}, LBN;-><init>(Landroid/graphics/Bitmap;LYH1;LMv1;)V

    check-cast v4, LDm;

    const-string v0, "thumbnail"

    const-string v1, "image_format"

    invoke-virtual {v4, v0, v1}, LDm;->h(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v4, LDm;->f:Ljava/util/HashMap;

    invoke-virtual {v3, v0}, Lim;->c(Ljava/util/Map;)V

    invoke-static {v3}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object v5

    :goto_8
    return-object v5

    :pswitch_1
    check-cast v3, LzQ0;

    check-cast v2, LIr0;

    invoke-virtual {v3, v2}, LzQ0;->d(LIr0;)LF00;

    move-result-object v0

    const-string v2, "fetch"

    const-string v6, "local"

    iget-object v7, p0, LyQ0;->g:Lys1;

    if-nez v0, :cond_9

    invoke-virtual {v3}, LzQ0;->e()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v7, v4, v0, v1}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    check-cast v4, LDm;

    invoke-virtual {v4, v6, v2}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_9

    :cond_9
    invoke-virtual {v0}, LF00;->A()V

    invoke-virtual {v3}, LzQ0;->e()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v7, v4, v3, v1}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    check-cast v4, LDm;

    invoke-virtual {v4, v6, v2}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, LF00;->H()V

    iget-object v1, v0, LF00;->j:Landroid/graphics/ColorSpace;

    const-string v2, "image_color_space"

    invoke-virtual {v4, v1, v2}, LDm;->h(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v5, v0

    :goto_9
    return-object v5

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Ljava/lang/Exception;)V
    .locals 3

    iget v0, p0, LyQ0;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Lu02;->f(Ljava/lang/Exception;)V

    return-void

    :pswitch_0
    invoke-super {p0, p1}, Lu02;->f(Ljava/lang/Exception;)V

    const-string p1, "VideoThumbnailProducer"

    const/4 v0, 0x0

    iget-object v1, p0, LyQ0;->g:Lys1;

    iget-object v2, p0, LyQ0;->h:Lvs1;

    invoke-interface {v1, v2, p1, v0}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string p1, "video"

    check-cast v2, LDm;

    const-string v0, "local"

    invoke-virtual {v2, v0, p1}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public g(Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, LyQ0;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Lu02;->g(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    const-string p1, "BackgroundThreadHandoffProducer"

    const/4 v0, 0x0

    iget-object v1, p0, LyQ0;->g:Lys1;

    iget-object v2, p0, LyQ0;->h:Lvs1;

    invoke-interface {v1, v2, p1, v0}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    iget-object p1, p0, LyQ0;->j:Lus1;

    check-cast p1, LW92;

    iget-object p1, p1, LW92;->b:Lus1;

    iget-object v0, p0, LyQ0;->i:Ljava/lang/Object;

    check-cast v0, Ljm;

    invoke-interface {p1, v0, v2}, Lus1;->b(Ljm;Lvs1;)V

    return-void

    :pswitch_1
    check-cast p1, LAN;

    invoke-super {p0, p1}, Lu02;->g(Ljava/lang/Object;)V

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, LyQ0;->g:Lys1;

    iget-object v1, p0, LyQ0;->h:Lvs1;

    const-string v2, "VideoThumbnailProducer"

    invoke-interface {v0, v1, v2, p1}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string p1, "video"

    check-cast v1, LDm;

    const-string v0, "local"

    invoke-virtual {v1, v0, p1}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
