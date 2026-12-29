.class public final Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LqY0;


# instance fields
.field public final a:LtO;

.field public final b:LuO;

.field public final c:LY81;

.field public final d:LSM;

.field public final e:LyV0;

.field public f:LwX;

.field public final g:LXO;

.field public final h:Z

.field public final i:I

.field public final j:J


# direct methods
.method public constructor <init>(LMJ;)V
    .locals 3

    new-instance v0, LtO;

    invoke-direct {v0, p1}, LtO;-><init>(LMJ;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtO;

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->a:LtO;

    new-instance p1, LbO;

    invoke-direct {p1}, LbO;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->f:LwX;

    new-instance p1, LY81;

    const/16 v0, 0x12

    invoke-direct {p1, v0}, LY81;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->c:LY81;

    sget-object p1, LxO;->o:LSM;

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->d:LSM;

    sget-object p1, Lqk0;->a:LuO;

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LuO;

    new-instance v0, LXO;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->g:LXO;

    new-instance v0, LyV0;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    iput-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->e:LyV0;

    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->i:I

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->j:J

    iput-boolean v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->h:Z

    iput-boolean v0, p1, LuO;->c:Z

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/MediaItem;)LtY0;
    .locals 12

    iget-object v0, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    iget-object v0, v0, Landroidx/media3/common/MediaItem$LocalConfiguration;->streamKeys:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    iget-object v3, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->c:LY81;

    if-nez v2, :cond_0

    new-instance v2, LbA2;

    invoke-direct {v2, v3, v0}, LbA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v3, v2

    :cond_0
    new-instance v0, Lzk0;

    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->f:LwX;

    check-cast v2, LbO;

    invoke-virtual {v2, p1}, LbO;->b(Landroidx/media3/common/MediaItem;)LvX;

    move-result-object v5

    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->d:LSM;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, LxO;

    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->a:LtO;

    iget-object v6, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->g:LXO;

    invoke-direct {v7, v2, v6, v3}, LxO;-><init>(LtO;LXO;LFk0;)V

    iget-boolean v10, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->h:Z

    iget v11, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->i:I

    iget-object v2, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->a:LtO;

    iget-object v3, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LuO;

    iget-object v4, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->e:LyV0;

    iget-wide v8, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->j:J

    move-object v1, p1

    invoke-direct/range {v0 .. v11}, Lzk0;-><init>(Landroidx/media3/common/MediaItem;LtO;Lqk0;LyV0;LvX;LXO;LxO;JZI)V

    return-object v0
.end method

.method public final b(LwX;)LqY0;
    .locals 1

    const-string v0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    invoke-static {p1, v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwX;

    iput-object p1, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->f:LwX;

    return-object p0
.end method

.method public final c(LRP;)V
    .locals 1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRP;

    iget-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LuO;

    iput-object p1, v0, LuO;->b:LRP;

    return-void
.end method

.method public final d(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/hls/HlsMediaSource$Factory;->b:LuO;

    iput-boolean p1, v0, LuO;->c:Z

    return-void
.end method
