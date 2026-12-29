.class public final Lyj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LuI0;
.implements LiA1;
.implements LE50;
.implements Lt41;
.implements LW01;
.implements LNm2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lyj1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LnA1;)V
    .locals 0

    const/4 p1, 0x2

    iput p1, p0, Lyj1;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic b(I)V
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq p0, v2, :cond_0

    const-string p0, "a"

    aput-object p0, v0, v1

    goto :goto_0

    :cond_0
    const-string p0, "b"

    aput-object p0, v0, v1

    :goto_0
    const-string p0, "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1"

    aput-object p0, v0, v2

    const/4 p0, 0x2

    const-string v1, "equals"

    aput-object v1, v0, p0

    const-string p0, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final c(ILjava/lang/String;)LHb;
    .locals 1

    sget-object v0, LXt2;->w:Ljava/util/WeakHashMap;

    new-instance v0, LHb;

    invoke-direct {v0, p0, p1}, LHb;-><init>(ILjava/lang/String;)V

    return-object v0
.end method

.method public static final e(ILjava/lang/String;)LFl2;
    .locals 2

    sget-object p0, LXt2;->w:Ljava/util/WeakHashMap;

    new-instance p0, LFl2;

    new-instance v0, Lax0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1, v1, v1}, Lax0;-><init>(IIII)V

    invoke-direct {p0, v0, p1}, LFl2;-><init>(Lax0;Ljava/lang/String;)V

    return-object p0
.end method

.method public static g(LfC;)LXt2;
    .locals 4

    sget-object v0, LP8;->f:LD02;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-static {v0}, Lyj1;->l(Landroid/view/View;)LXt2;

    move-result-object v1

    invoke-virtual {p0, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p0, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_0

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_1

    :cond_0
    new-instance v3, LUN1;

    const/16 v2, 0x10

    invoke-direct {v3, v2, v1, v0}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v3, p0}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    return-object v1
.end method

.method public static synthetic k(Lyj1;LXD0;)V
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    invoke-virtual {p0, p1, v0}, Lyj1;->j(LXD0;Ljava/util/List;)V

    return-void
.end method

.method public static l(Landroid/view/View;)LXt2;
    .locals 2

    sget-object v0, LXt2;->w:Ljava/util/WeakHashMap;

    monitor-enter v0

    :try_start_0
    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, LXt2;

    invoke-direct {v1, p0}, LXt2;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, p0, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    check-cast v1, LXt2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :goto_1
    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 3

    new-instance v0, Ls12;

    const-class v1, Landroid/net/Uri;

    const-class v2, Ljava/io/InputStream;

    invoke-virtual {p1, v1, v2}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ls12;-><init>(LV01;I)V

    return-object v0
.end method

.method public a(Lig2;Lig2;)Z
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    invoke-static {p1}, Lyj1;->b(I)V

    throw v0

    :cond_1
    const/4 p1, 0x0

    invoke-static {p1}, Lyj1;->b(I)V

    throw v0
.end method

.method public create()Ljava/lang/Object;
    .locals 2

    :try_start_0
    new-instance v0, LgL1;

    const-string v1, "SHA-256"

    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v1

    invoke-direct {v0, v1}, LgL1;-><init>(Ljava/security/MessageDigest;)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public d(Landroid/media/MediaExtractor;Ljava/lang/Object;)V
    .locals 6

    check-cast p2, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v2

    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v4

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaExtractor;->setDataSource(Ljava/io/FileDescriptor;JJ)V

    return-void
.end method

.method public f(Lig2;Ljava/util/List;)LOg2;
    .locals 4

    const-string v0, "typeConstructor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    const-string v1, "getParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEg2;

    if-eqz v2, :cond_1

    invoke-interface {v2}, LEg2;->K()Z

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    invoke-interface {p1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEg2;

    invoke-interface {v1}, Lzx;->o()Lig2;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    invoke-static {v0, p2}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p1

    new-instance p2, LJZ1;

    const/4 v0, 0x1

    invoke-direct {p2, p1, v0}, LJZ1;-><init>(Ljava/lang/Object;I)V

    return-object p2

    :cond_1
    new-instance p1, LFu0;

    check-cast v0, Ljava/util/Collection;

    const/4 v1, 0x0

    new-array v2, v1, [LEg2;

    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LEg2;

    check-cast p2, Ljava/util/Collection;

    new-array v2, v1, [LIg2;

    invoke-interface {p2, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [LIg2;

    invoke-direct {p1, v0, p2, v1}, LFu0;-><init>([LEg2;[LIg2;Z)V

    return-object p1
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lyj1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topWillAppear"

    return-object v0

    :pswitch_0
    const-string v0, "topDidDisappear"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public h()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lyj1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "onWillAppear"

    return-object v0

    :pswitch_0
    const-string v0, "onDidDisappear"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public i(Landroid/media/MediaMetadataRetriever;Ljava/lang/Object;)V
    .locals 6

    check-cast p2, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v2

    invoke-virtual {p2}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v4

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/io/FileDescriptor;JJ)V

    return-void
.end method

.method public j(LXD0;Ljava/util/List;)V
    .locals 1

    const-string v0, "kClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "typeArgumentsSerializers"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
