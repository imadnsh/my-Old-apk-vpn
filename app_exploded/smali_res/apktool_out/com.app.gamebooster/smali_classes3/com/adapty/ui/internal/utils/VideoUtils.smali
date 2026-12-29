.class public final Lcom/adapty/ui/internal/utils/VideoUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a?\u0010\u0012\u001a*\u0012&\u0012$\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000e\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00110\u000f0\r0\u000c2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00108\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00108\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0015\"\u0014\u0010\u0017\u001a\u00020\u00108\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroid/content/Context;",
        "context",
        "Landroidx/media3/exoplayer/ExoPlayer;",
        "createPlayer",
        "(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;",
        "LDs;",
        "createPlayerCache",
        "(Landroid/content/Context;)LDs;",
        "Landroid/net/Uri;",
        "Landroidx/media3/common/MediaItem;",
        "asMediaItem",
        "(Landroid/net/Uri;)Landroidx/media3/common/MediaItem;",
        "",
        "Lkotlin/Pair;",
        "LXD0;",
        "",
        "",
        "Lcom/adapty/internal/di/DIObject;",
        "providePlayerDeps",
        "(Landroid/content/Context;)Ljava/lang/Iterable;",
        "VERSION_NAME",
        "Ljava/lang/String;",
        "LOG_PREFIX",
        "LOG_PREFIX_ERROR",
        "adapty-ui-video_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final LOG_PREFIX:Ljava/lang/String; = "UI (video) v4.0.0:"

.field public static final LOG_PREFIX_ERROR:Ljava/lang/String; = "UI (video) v4.0.0 error:"

.field public static final VERSION_NAME:Ljava/lang/String; = "4.0.0"


# direct methods
.method public static final synthetic access$createPlayerCache(Landroid/content/Context;)LDs;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/utils/VideoUtils;->createPlayerCache(Landroid/content/Context;)LDs;

    move-result-object p0

    return-object p0
.end method

.method public static final asMediaItem(Landroid/net/Uri;)Landroidx/media3/common/MediaItem;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Landroidx/media3/common/MediaItem;->fromUri(Landroid/net/Uri;)Landroidx/media3/common/MediaItem;

    move-result-object p0

    const-string v0, "fromUri(this)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final createPlayer(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v2, LDs;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v1, v0, v2, v0}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDs;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    invoke-static {v1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_0

    check-cast v1, LDs;

    new-instance v0, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;

    invoke-direct {v0, p0, v1}, Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;-><init>(Landroid/content/Context;LDs;)V

    new-instance v1, Landroidx/media3/exoplayer/ExoPlayer$Builder;

    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;-><init>(Landroid/content/Context;)V

    new-instance p0, LgP;

    new-instance v2, LjO;

    invoke-direct {v2}, LjO;-><init>()V

    invoke-direct {p0, v0, v2}, LgP;-><init>(LMJ;LjO;)V

    invoke-virtual {v1, p0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->setMediaSourceFactory(LqY0;)Landroidx/media3/exoplayer/ExoPlayer$Builder;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->build()Landroidx/media3/exoplayer/ExoPlayer;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object p0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/utils/VideoUtils$createPlayer$cache$2$1;

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/utils/VideoUtils$createPlayer$cache$2$1;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v0
.end method

.method private static final createPlayerCache(Landroid/content/Context;)LDs;
    .locals 7

    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "AdaptyUI/video"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v1, LsU1;

    new-instance v2, LSM0;

    invoke-direct {v2}, LSM0;-><init>()V

    new-instance v3, LAZ1;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const/4 v4, 0x0

    const/4 v5, 0x1

    const-string v6, "exoplayer_internal.db"

    invoke-direct {v3, p0, v6, v4, v5}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    invoke-direct {v1, v0, v2, v3}, LsU1;-><init>(Ljava/io/File;LSM0;LAZ1;)V

    return-object v1
.end method

.method public static final providePlayerDeps(Landroid/content/Context;)Ljava/lang/Iterable;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/lang/Iterable<",
            "Lkotlin/Pair<",
            "LXD0;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/di/DIObject<",
            "*>;>;>;>;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v0, LDs;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    new-instance v2, Lcom/adapty/ui/internal/utils/VideoUtils$providePlayerDeps$1;

    invoke-direct {v2, p0}, Lcom/adapty/ui/internal/utils/VideoUtils$providePlayerDeps$1;-><init>(Landroid/content/Context;)V

    const/4 p0, 0x0

    const/4 v3, 0x2

    invoke-static {v1, v2, p0, v3, p0}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object p0

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    return-object p0
.end method
