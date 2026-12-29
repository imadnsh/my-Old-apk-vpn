.class public final Landroidx/media3/exoplayer/o;
.super Landroidx/media3/common/BasePlayer;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/ExoPlayer;
.implements Landroidx/media3/exoplayer/ExoPlayer$AudioComponent;
.implements Landroidx/media3/exoplayer/ExoPlayer$VideoComponent;
.implements Landroidx/media3/exoplayer/ExoPlayer$TextComponent;
.implements Landroidx/media3/exoplayer/ExoPlayer$DeviceComponent;


# instance fields
.field public final a:Landroidx/media3/exoplayer/ExoPlayerImpl;

.field public final b:Landroidx/media3/common/util/ConditionVariable;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/ExoPlayer$Builder;)V
    .locals 2

    invoke-direct {p0}, Landroidx/media3/common/BasePlayer;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ConditionVariable;

    invoke-direct {v0}, Landroidx/media3/common/util/ConditionVariable;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/o;->b:Landroidx/media3/common/util/ConditionVariable;

    :try_start_0
    new-instance v1, Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-direct {v1, p1, p0}, Landroidx/media3/exoplayer/ExoPlayerImpl;-><init>(Landroidx/media3/exoplayer/ExoPlayer$Builder;Landroidx/media3/common/Player;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->open()Z

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->b:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->open()Z

    throw p1
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->b:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->blockUninterruptible()V

    return-void
.end method

.method public final addAnalyticsListener(LO7;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addAnalyticsListener(LO7;)V

    return-void
.end method

.method public final addAudioOffloadListener(Landroidx/media3/exoplayer/ExoPlayer$AudioOffloadListener;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addAudioOffloadListener(Landroidx/media3/exoplayer/ExoPlayer$AudioOffloadListener;)V

    return-void
.end method

.method public final addListener(Landroidx/media3/common/Player$Listener;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addListener(Landroidx/media3/common/Player$Listener;)V

    return-void
.end method

.method public final addMediaItems(ILjava/util/List;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addMediaItems(ILjava/util/List;)V

    return-void
.end method

.method public final addMediaSource(ILtY0;)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addMediaSource(ILtY0;)V

    return-void
.end method

.method public final addMediaSource(LtY0;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addMediaSource(LtY0;)V

    return-void
.end method

.method public final addMediaSources(ILjava/util/List;)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addMediaSources(ILjava/util/List;)V

    return-void
.end method

.method public final addMediaSources(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->addMediaSources(Ljava/util/List;)V

    return-void
.end method

.method public final clearAuxEffectInfo()V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearAuxEffectInfo()V

    return-void
.end method

.method public final clearCameraMotionListener(LUt;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearCameraMotionListener(LUt;)V

    return-void
.end method

.method public final clearVideoFrameMetadataListener(LUm2;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearVideoFrameMetadataListener(LUm2;)V

    return-void
.end method

.method public final clearVideoSurface()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearVideoSurface()V

    return-void
.end method

.method public final clearVideoSurface(Landroid/view/Surface;)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearVideoSurface(Landroid/view/Surface;)V

    return-void
.end method

.method public final clearVideoSurfaceHolder(Landroid/view/SurfaceHolder;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearVideoSurfaceHolder(Landroid/view/SurfaceHolder;)V

    return-void
.end method

.method public final clearVideoSurfaceView(Landroid/view/SurfaceView;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearVideoSurfaceView(Landroid/view/SurfaceView;)V

    return-void
.end method

.method public final clearVideoTextureView(Landroid/view/TextureView;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->clearVideoTextureView(Landroid/view/TextureView;)V

    return-void
.end method

.method public final createMessage(Lwp1;)Lxp1;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->createMessage(Lwp1;)Lxp1;

    move-result-object p1

    return-object p1
.end method

.method public final decreaseDeviceVolume()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->decreaseDeviceVolume()V

    return-void
.end method

.method public final decreaseDeviceVolume(I)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->decreaseDeviceVolume(I)V

    return-void
.end method

.method public final getAnalyticsCollector()LJ7;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getAnalyticsCollector()LJ7;

    move-result-object v0

    return-object v0
.end method

.method public final getApplicationLooper()Landroid/os/Looper;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getApplicationLooper()Landroid/os/Looper;

    move-result-object v0

    return-object v0
.end method

.method public final getAudioAttributes()Landroidx/media3/common/AudioAttributes;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getAudioAttributes()Landroidx/media3/common/AudioAttributes;

    move-result-object v0

    return-object v0
.end method

.method public final getAudioComponent()Landroidx/media3/exoplayer/ExoPlayer$AudioComponent;
    .locals 0

    return-object p0
.end method

.method public final getAudioDecoderCounters()LIM;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getAudioDecoderCounters()LIM;

    move-result-object v0

    return-object v0
.end method

.method public final getAudioFormat()Landroidx/media3/common/Format;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getAudioFormat()Landroidx/media3/common/Format;

    move-result-object v0

    return-object v0
.end method

.method public final getAudioSessionId()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getAudioSessionId()I

    move-result v0

    return v0
.end method

.method public final getAvailableCommands()Landroidx/media3/common/Player$Commands;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getAvailableCommands()Landroidx/media3/common/Player$Commands;

    move-result-object v0

    return-object v0
.end method

.method public final getBufferedPosition()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getBufferedPosition()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getClock()Landroidx/media3/common/util/Clock;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getClock()Landroidx/media3/common/util/Clock;

    move-result-object v0

    return-object v0
.end method

.method public final getContentBufferedPosition()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getContentBufferedPosition()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getContentPosition()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getContentPosition()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getCurrentAdGroupIndex()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentAdGroupIndex()I

    move-result v0

    return v0
.end method

.method public final getCurrentAdIndexInAdGroup()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentAdIndexInAdGroup()I

    move-result v0

    return v0
.end method

.method public final getCurrentCues()Landroidx/media3/common/text/CueGroup;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentCues()Landroidx/media3/common/text/CueGroup;

    move-result-object v0

    return-object v0
.end method

.method public final getCurrentMediaItemIndex()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentMediaItemIndex()I

    move-result v0

    return v0
.end method

.method public final getCurrentPeriodIndex()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentPeriodIndex()I

    move-result v0

    return v0
.end method

.method public final getCurrentPosition()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentPosition()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getCurrentTimeline()Landroidx/media3/common/Timeline;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v0

    return-object v0
.end method

.method public final getCurrentTrackGroups()LVc2;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentTrackGroups()LVc2;

    move-result-object v0

    return-object v0
.end method

.method public final getCurrentTrackSelections()Lbd2;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentTrackSelections()Lbd2;

    move-result-object v0

    return-object v0
.end method

.method public final getCurrentTracks()Landroidx/media3/common/Tracks;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getCurrentTracks()Landroidx/media3/common/Tracks;

    move-result-object v0

    return-object v0
.end method

.method public final getDeviceComponent()Landroidx/media3/exoplayer/ExoPlayer$DeviceComponent;
    .locals 0

    return-object p0
.end method

.method public final getDeviceInfo()Landroidx/media3/common/DeviceInfo;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getDeviceInfo()Landroidx/media3/common/DeviceInfo;

    move-result-object v0

    return-object v0
.end method

.method public final getDeviceVolume()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getDeviceVolume()I

    move-result v0

    return v0
.end method

.method public final getDuration()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getDuration()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getMaxSeekToPreviousPosition()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getMaxSeekToPreviousPosition()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getMediaMetadata()Landroidx/media3/common/MediaMetadata;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getMediaMetadata()Landroidx/media3/common/MediaMetadata;

    move-result-object v0

    return-object v0
.end method

.method public final getPauseAtEndOfMediaItems()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPauseAtEndOfMediaItems()Z

    move-result v0

    return v0
.end method

.method public final getPlayWhenReady()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlayWhenReady()Z

    move-result v0

    return v0
.end method

.method public final getPlaybackLooper()Landroid/os/Looper;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlaybackLooper()Landroid/os/Looper;

    move-result-object v0

    return-object v0
.end method

.method public final getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;

    move-result-object v0

    return-object v0
.end method

.method public final getPlaybackState()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlaybackState()I

    move-result v0

    return v0
.end method

.method public final getPlaybackSuppressionReason()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlaybackSuppressionReason()I

    move-result v0

    return v0
.end method

.method public final bridge synthetic getPlayerError()Landroidx/media3/common/PlaybackException;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->getPlayerError()Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    return-object v0
.end method

.method public final getPlayerError()Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 1

    .line 2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlayerError()Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    return-object v0
.end method

.method public final getPlaylistMetadata()Landroidx/media3/common/MediaMetadata;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPlaylistMetadata()Landroidx/media3/common/MediaMetadata;

    move-result-object v0

    return-object v0
.end method

.method public final getPreloadConfiguration()Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getPreloadConfiguration()Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;

    move-result-object v0

    return-object v0
.end method

.method public final getRenderer(I)LTG1;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getRenderer(I)LTG1;

    move-result-object p1

    return-object p1
.end method

.method public final getRendererCount()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getRendererCount()I

    move-result v0

    return v0
.end method

.method public final getRendererType(I)I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getRendererType(I)I

    move-result p1

    return p1
.end method

.method public final getRepeatMode()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getRepeatMode()I

    move-result v0

    return v0
.end method

.method public final getSeekBackIncrement()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getSeekBackIncrement()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getSeekForwardIncrement()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getSeekForwardIncrement()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getSeekParameters()LWO1;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getSeekParameters()LWO1;

    move-result-object v0

    return-object v0
.end method

.method public final getShuffleModeEnabled()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getShuffleModeEnabled()Z

    move-result v0

    return v0
.end method

.method public final getSkipSilenceEnabled()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getSkipSilenceEnabled()Z

    move-result v0

    return v0
.end method

.method public final getSurfaceSize()Landroidx/media3/common/util/Size;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getSurfaceSize()Landroidx/media3/common/util/Size;

    move-result-object v0

    return-object v0
.end method

.method public final getTextComponent()Landroidx/media3/exoplayer/ExoPlayer$TextComponent;
    .locals 0

    return-object p0
.end method

.method public final getTotalBufferedDuration()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getTotalBufferedDuration()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v0

    return-object v0
.end method

.method public final getTrackSelector()Lfd2;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getTrackSelector()Lfd2;

    move-result-object v0

    return-object v0
.end method

.method public final getVideoChangeFrameRateStrategy()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getVideoChangeFrameRateStrategy()I

    move-result v0

    return v0
.end method

.method public final getVideoComponent()Landroidx/media3/exoplayer/ExoPlayer$VideoComponent;
    .locals 0

    return-object p0
.end method

.method public final getVideoDecoderCounters()LIM;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getVideoDecoderCounters()LIM;

    move-result-object v0

    return-object v0
.end method

.method public final getVideoFormat()Landroidx/media3/common/Format;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getVideoFormat()Landroidx/media3/common/Format;

    move-result-object v0

    return-object v0
.end method

.method public final getVideoScalingMode()I
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getVideoScalingMode()I

    move-result v0

    return v0
.end method

.method public final getVideoSize()Landroidx/media3/common/VideoSize;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getVideoSize()Landroidx/media3/common/VideoSize;

    move-result-object v0

    return-object v0
.end method

.method public final getVolume()F
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->getVolume()F

    move-result v0

    return v0
.end method

.method public final increaseDeviceVolume()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->increaseDeviceVolume()V

    return-void
.end method

.method public final increaseDeviceVolume(I)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->increaseDeviceVolume(I)V

    return-void
.end method

.method public final isDeviceMuted()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->isDeviceMuted()Z

    move-result v0

    return v0
.end method

.method public final isLoading()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->isLoading()Z

    move-result v0

    return v0
.end method

.method public final isPlayingAd()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->isPlayingAd()Z

    move-result v0

    return v0
.end method

.method public final isReleased()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->isReleased()Z

    move-result v0

    return v0
.end method

.method public final isSleepingForOffload()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->isSleepingForOffload()Z

    move-result v0

    return v0
.end method

.method public final isTunnelingEnabled()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->isTunnelingEnabled()Z

    move-result v0

    return v0
.end method

.method public final moveMediaItems(III)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/ExoPlayerImpl;->moveMediaItems(III)V

    return-void
.end method

.method public final prepare()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->prepare()V

    return-void
.end method

.method public final prepare(LtY0;)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->prepare(LtY0;)V

    return-void
.end method

.method public final prepare(LtY0;ZZ)V
    .locals 1

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/ExoPlayerImpl;->prepare(LtY0;ZZ)V

    return-void
.end method

.method public final release()V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->release()V

    return-void
.end method

.method public final removeAnalyticsListener(LO7;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->removeAnalyticsListener(LO7;)V

    return-void
.end method

.method public final removeAudioOffloadListener(Landroidx/media3/exoplayer/ExoPlayer$AudioOffloadListener;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->removeAudioOffloadListener(Landroidx/media3/exoplayer/ExoPlayer$AudioOffloadListener;)V

    return-void
.end method

.method public final removeListener(Landroidx/media3/common/Player$Listener;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->removeListener(Landroidx/media3/common/Player$Listener;)V

    return-void
.end method

.method public final removeMediaItems(II)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->removeMediaItems(II)V

    return-void
.end method

.method public final replaceMediaItems(IILjava/util/List;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/ExoPlayerImpl;->replaceMediaItems(IILjava/util/List;)V

    return-void
.end method

.method public final seekTo(IJIZ)V
    .locals 6

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    move v1, p1

    move-wide v2, p2

    move v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/ExoPlayerImpl;->seekTo(IJIZ)V

    return-void
.end method

.method public final setAudioAttributes(Landroidx/media3/common/AudioAttributes;Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setAudioAttributes(Landroidx/media3/common/AudioAttributes;Z)V

    return-void
.end method

.method public final setAudioSessionId(I)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setAudioSessionId(I)V

    return-void
.end method

.method public final setAuxEffectInfo(Landroidx/media3/common/AuxEffectInfo;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setAuxEffectInfo(Landroidx/media3/common/AuxEffectInfo;)V

    return-void
.end method

.method public final setCameraMotionListener(LUt;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setCameraMotionListener(LUt;)V

    return-void
.end method

.method public final setDeviceMuted(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setDeviceMuted(Z)V

    return-void
.end method

.method public final setDeviceMuted(ZI)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setDeviceMuted(ZI)V

    return-void
.end method

.method public final setDeviceVolume(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setDeviceVolume(I)V

    return-void
.end method

.method public final setDeviceVolume(II)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setDeviceVolume(II)V

    return-void
.end method

.method public final setForegroundMode(Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setForegroundMode(Z)V

    return-void
.end method

.method public final setHandleAudioBecomingNoisy(Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setHandleAudioBecomingNoisy(Z)V

    return-void
.end method

.method public final setImageOutput(Landroidx/media3/exoplayer/image/ImageOutput;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setImageOutput(Landroidx/media3/exoplayer/image/ImageOutput;)V

    return-void
.end method

.method public final setMediaItems(Ljava/util/List;IJ)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaItems(Ljava/util/List;IJ)V

    return-void
.end method

.method public final setMediaItems(Ljava/util/List;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaItems(Ljava/util/List;Z)V

    return-void
.end method

.method public final setMediaSource(LtY0;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaSource(LtY0;)V

    return-void
.end method

.method public final setMediaSource(LtY0;J)V
    .locals 1

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaSource(LtY0;J)V

    return-void
.end method

.method public final setMediaSource(LtY0;Z)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaSource(LtY0;Z)V

    return-void
.end method

.method public final setMediaSources(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 2
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaSources(Ljava/util/List;)V

    return-void
.end method

.method public final setMediaSources(Ljava/util/List;IJ)V
    .locals 1

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaSources(Ljava/util/List;IJ)V

    return-void
.end method

.method public final setMediaSources(Ljava/util/List;Z)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setMediaSources(Ljava/util/List;Z)V

    return-void
.end method

.method public final setPauseAtEndOfMediaItems(Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPauseAtEndOfMediaItems(Z)V

    return-void
.end method

.method public final setPlayWhenReady(Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPlayWhenReady(Z)V

    return-void
.end method

.method public final setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V

    return-void
.end method

.method public final setPlaylistMetadata(Landroidx/media3/common/MediaMetadata;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPlaylistMetadata(Landroidx/media3/common/MediaMetadata;)V

    return-void
.end method

.method public final setPreferredAudioDevice(Landroid/media/AudioDeviceInfo;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPreferredAudioDevice(Landroid/media/AudioDeviceInfo;)V

    return-void
.end method

.method public final setPreloadConfiguration(Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPreloadConfiguration(Landroidx/media3/exoplayer/ExoPlayer$PreloadConfiguration;)V

    return-void
.end method

.method public final setPriority(I)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPriority(I)V

    return-void
.end method

.method public final setPriorityTaskManager(Landroidx/media3/common/PriorityTaskManager;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setPriorityTaskManager(Landroidx/media3/common/PriorityTaskManager;)V

    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setRepeatMode(I)V

    return-void
.end method

.method public final setSeekParameters(LWO1;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setSeekParameters(LWO1;)V

    return-void
.end method

.method public final setShuffleModeEnabled(Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setShuffleModeEnabled(Z)V

    return-void
.end method

.method public final setShuffleOrder(LWT1;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setShuffleOrder(LWT1;)V

    return-void
.end method

.method public final setSkipSilenceEnabled(Z)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setSkipSilenceEnabled(Z)V

    return-void
.end method

.method public final setTrackSelectionParameters(Landroidx/media3/common/TrackSelectionParameters;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setTrackSelectionParameters(Landroidx/media3/common/TrackSelectionParameters;)V

    return-void
.end method

.method public final setVideoChangeFrameRateStrategy(I)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoChangeFrameRateStrategy(I)V

    return-void
.end method

.method public final setVideoEffects(Ljava/util/List;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoEffects(Ljava/util/List;)V

    return-void
.end method

.method public final setVideoFrameMetadataListener(LUm2;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoFrameMetadataListener(LUm2;)V

    return-void
.end method

.method public final setVideoScalingMode(I)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoScalingMode(I)V

    return-void
.end method

.method public final setVideoSurface(Landroid/view/Surface;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoSurface(Landroid/view/Surface;)V

    return-void
.end method

.method public final setVideoSurfaceHolder(Landroid/view/SurfaceHolder;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoSurfaceHolder(Landroid/view/SurfaceHolder;)V

    return-void
.end method

.method public final setVideoSurfaceView(Landroid/view/SurfaceView;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoSurfaceView(Landroid/view/SurfaceView;)V

    return-void
.end method

.method public final setVideoTextureView(Landroid/view/TextureView;)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVideoTextureView(Landroid/view/TextureView;)V

    return-void
.end method

.method public final setVolume(F)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setVolume(F)V

    return-void
.end method

.method public final setWakeMode(I)V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayerImpl;->setWakeMode(I)V

    return-void
.end method

.method public final stop()V
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/o;->a()V

    iget-object v0, p0, Landroidx/media3/exoplayer/o;->a:Landroidx/media3/exoplayer/ExoPlayerImpl;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayerImpl;->stop()V

    return-void
.end method
