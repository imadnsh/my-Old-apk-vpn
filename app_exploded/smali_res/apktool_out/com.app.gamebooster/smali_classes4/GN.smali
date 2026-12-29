.class public final LGN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOJ;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/ArrayList;

.field public final c:LOJ;

.field public d:LT60;

.field public e:Lwi;

.field public f:LJE;

.field public g:LOJ;

.field public h:Lvi2;

.field public i:LLJ;

.field public j:Lly1;

.field public k:LOJ;


# direct methods
.method public constructor <init>(Landroid/content/Context;LOJ;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LGN;->a:Landroid/content/Context;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOJ;

    iput-object p1, p0, LGN;->c:LOJ;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LGN;->b:Ljava/util/ArrayList;

    return-void
.end method

.method public static k(LOJ;Lud2;)V
    .locals 0

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, LOJ;->addTransferListener(Lud2;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final addTransferListener(Lud2;)V
    .locals 1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LGN;->c:LOJ;

    invoke-interface {v0, p1}, LOJ;->addTransferListener(Lud2;)V

    iget-object v0, p0, LGN;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LGN;->d:LT60;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    iget-object v0, p0, LGN;->e:Lwi;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    iget-object v0, p0, LGN;->f:LJE;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    iget-object v0, p0, LGN;->g:LOJ;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    iget-object v0, p0, LGN;->h:Lvi2;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    iget-object v0, p0, LGN;->i:LLJ;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    iget-object v0, p0, LGN;->j:Lly1;

    invoke-static {v0, p1}, LGN;->k(LOJ;Lud2;)V

    return-void
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, LGN;->k:LOJ;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    :try_start_0
    invoke-interface {v0}, LOJ;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v1, p0, LGN;->k:LOJ;

    return-void

    :catchall_0
    move-exception v0

    iput-object v1, p0, LGN;->k:LOJ;

    throw v0

    :cond_0
    return-void
.end method

.method public final getResponseHeaders()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LGN;->k:LOJ;

    if-nez v0, :cond_0

    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    return-object v0

    :cond_0
    invoke-interface {v0}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, LGN;->k:LOJ;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-interface {v0}, LOJ;->getUri()Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method

.method public final j(LOJ;)V
    .locals 3

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LGN;->b:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lud2;

    invoke-interface {p1, v1}, LOJ;->addTransferListener(Lud2;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final open(LSJ;)J
    .locals 5

    iget-object v0, p0, LGN;->k:LOJ;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p1, LSJ;->a:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Landroidx/media3/common/util/Util;->isLocalFileUri(Landroid/net/Uri;)Z

    move-result v3

    iget-object v4, p0, LGN;->a:Landroid/content/Context;

    if-eqz v3, :cond_4

    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v2, "/android_asset/"

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LGN;->e:Lwi;

    if-nez v0, :cond_1

    new-instance v0, Lwi;

    invoke-direct {v0, v4}, Lwi;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LGN;->e:Lwi;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_1
    iget-object v0, p0, LGN;->e:Lwi;

    iput-object v0, p0, LGN;->k:LOJ;

    goto/16 :goto_3

    :cond_2
    iget-object v0, p0, LGN;->d:LT60;

    if-nez v0, :cond_3

    new-instance v0, LT60;

    invoke-direct {v0, v1}, Lmm;-><init>(Z)V

    iput-object v0, p0, LGN;->d:LT60;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_3
    iget-object v0, p0, LGN;->d:LT60;

    iput-object v0, p0, LGN;->k:LOJ;

    goto/16 :goto_3

    :cond_4
    const-string v0, "asset"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, LGN;->e:Lwi;

    if-nez v0, :cond_5

    new-instance v0, Lwi;

    invoke-direct {v0, v4}, Lwi;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LGN;->e:Lwi;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_5
    iget-object v0, p0, LGN;->e:Lwi;

    iput-object v0, p0, LGN;->k:LOJ;

    goto/16 :goto_3

    :cond_6
    const-string v0, "content"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, p0, LGN;->f:LJE;

    if-nez v0, :cond_7

    new-instance v0, LJE;

    invoke-direct {v0, v4}, LJE;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LGN;->f:LJE;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_7
    iget-object v0, p0, LGN;->f:LJE;

    iput-object v0, p0, LGN;->k:LOJ;

    goto/16 :goto_3

    :cond_8
    const-string v0, "rtmp"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    iget-object v3, p0, LGN;->c:LOJ;

    if-eqz v0, :cond_a

    iget-object v0, p0, LGN;->g:LOJ;

    if-nez v0, :cond_9

    :try_start_0
    const-string v0, "androidx.media3.datasource.rtmp.RtmpDataSource"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOJ;

    iput-object v0, p0, LGN;->g:LOJ;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Error instantiating RTMP extension"

    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :catch_1
    const-string v0, "DefaultDataSource"

    const-string v1, "Attempting to play RTMP stream without depending on the RTMP extension"

    invoke-static {v0, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    iget-object v0, p0, LGN;->g:LOJ;

    if-nez v0, :cond_9

    iput-object v3, p0, LGN;->g:LOJ;

    :cond_9
    iget-object v0, p0, LGN;->g:LOJ;

    iput-object v0, p0, LGN;->k:LOJ;

    goto :goto_3

    :cond_a
    const-string v0, "udp"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    iget-object v0, p0, LGN;->h:Lvi2;

    if-nez v0, :cond_b

    new-instance v0, Lvi2;

    invoke-direct {v0}, Lvi2;-><init>()V

    iput-object v0, p0, LGN;->h:Lvi2;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_b
    iget-object v0, p0, LGN;->h:Lvi2;

    iput-object v0, p0, LGN;->k:LOJ;

    goto :goto_3

    :cond_c
    const-string v0, "data"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object v0, p0, LGN;->i:LLJ;

    if-nez v0, :cond_d

    new-instance v0, LLJ;

    invoke-direct {v0, v1}, Lmm;-><init>(Z)V

    iput-object v0, p0, LGN;->i:LLJ;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_d
    iget-object v0, p0, LGN;->i:LLJ;

    iput-object v0, p0, LGN;->k:LOJ;

    goto :goto_3

    :cond_e
    const-string v0, "rawresource"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    const-string v0, "android.resource"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    goto :goto_2

    :cond_f
    iput-object v3, p0, LGN;->k:LOJ;

    goto :goto_3

    :cond_10
    :goto_2
    iget-object v0, p0, LGN;->j:Lly1;

    if-nez v0, :cond_11

    new-instance v0, Lly1;

    invoke-direct {v0, v4}, Lly1;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LGN;->j:Lly1;

    invoke-virtual {p0, v0}, LGN;->j(LOJ;)V

    :cond_11
    iget-object v0, p0, LGN;->j:Lly1;

    iput-object v0, p0, LGN;->k:LOJ;

    :goto_3
    iget-object v0, p0, LGN;->k:LOJ;

    invoke-interface {v0, p1}, LOJ;->open(LSJ;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final read([BII)I
    .locals 1

    iget-object v0, p0, LGN;->k:LOJ;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOJ;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    return p1
.end method
