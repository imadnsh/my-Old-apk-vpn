.class public final LbO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LwX;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Landroidx/media3/common/MediaItem$DrmConfiguration;

.field public c:LaO;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LbO;->a:Ljava/lang/Object;

    return-void
.end method

.method public static a(Landroidx/media3/common/MediaItem$DrmConfiguration;)LaO;
    .locals 14

    new-instance v0, LyO;

    invoke-direct {v0}, LyO;-><init>()V

    new-instance v4, Lne0;

    iget-object v1, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->licenseUri:Landroid/net/Uri;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_0
    iget-boolean v2, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->forceDefaultLicenseUri:Z

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    const/4 v3, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_2

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    move v6, v5

    goto :goto_2

    :cond_2
    :goto_1
    move v6, v3

    :goto_2
    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iput-object v0, v4, Lne0;->b:Ljava/lang/Object;

    iput-object v1, v4, Lne0;->c:Ljava/lang/Object;

    iput-boolean v2, v4, Lne0;->a:Z

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, v4, Lne0;->d:Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->licenseRequestHeaders:Lrs0;

    invoke-virtual {v0}, Lrs0;->c()Lvs0;

    move-result-object v0

    invoke-virtual {v0}, Lfs0;->l()Luj2;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, v4, Lne0;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/HashMap;

    monitor-enter v6

    :try_start_0
    iget-object v7, v4, Lne0;->d:Ljava/lang/Object;

    check-cast v7, Ljava/util/HashMap;

    invoke-virtual {v7, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v6

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object p0, v0

    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget v1, Landroidx/media3/common/C;->INDEX_UNSET:I

    new-instance v9, LXO;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->scheme:Ljava/util/UUID;

    sget-object v2, LZd0;->d:LWd0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/UUID;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWd0;

    iget-boolean v6, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->multiSession:Z

    iget-boolean v8, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->playClearContentWithoutKey:Z

    iget-object v7, p0, Landroidx/media3/common/MediaItem$DrmConfiguration;->forcedSessionTrackTypes:Lns0;

    invoke-static {v7}, LUv2;->r0(Ljava/util/Collection;)[I

    move-result-object v7

    array-length v10, v7

    move v11, v5

    :goto_4
    if-ge v11, v10, :cond_6

    aget v12, v7, v11

    const/4 v13, 0x2

    if-eq v12, v13, :cond_5

    if-ne v12, v3, :cond_4

    goto :goto_5

    :cond_4
    move v12, v5

    goto :goto_6

    :cond_5
    :goto_5
    move v12, v3

    :goto_6
    invoke-static {v12}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_4

    :cond_6
    invoke-virtual {v7}, [I->clone()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, [I

    move-object v3, v2

    move-object v2, v1

    new-instance v1, LaO;

    move-object v5, v0

    invoke-direct/range {v1 .. v9}, LaO;-><init>(Ljava/util/UUID;LWd0;Lne0;Ljava/util/HashMap;Z[IZLXO;)V

    invoke-virtual {p0}, Landroidx/media3/common/MediaItem$DrmConfiguration;->getKeySetId()[B

    move-result-object p0

    iget-object v0, v1, LaO;->m:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput-object p0, v1, LaO;->v:[B

    return-object v1
.end method


# virtual methods
.method public final b(Landroidx/media3/common/MediaItem;)LvX;
    .locals 2

    iget-object v0, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    iget-object p1, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->drmConfiguration:Landroidx/media3/common/MediaItem$DrmConfiguration;

    if-nez p1, :cond_0

    sget-object p1, LvX;->a:LtX;

    return-object p1

    :cond_0
    iget-object v0, p0, LbO;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LbO;->b:Landroidx/media3/common/MediaItem$DrmConfiguration;

    invoke-static {p1, v1}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iput-object p1, p0, LbO;->b:Landroidx/media3/common/MediaItem$DrmConfiguration;

    invoke-static {p1}, LbO;->a(Landroidx/media3/common/MediaItem$DrmConfiguration;)LaO;

    move-result-object p1

    iput-object p1, p0, LbO;->c:LaO;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, LbO;->c:LaO;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvX;

    monitor-exit v0

    return-object p1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
