package androidx.media3.exoplayer;

import android.media.AudioDeviceInfo;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Size;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.List;
import p000.AbstractC10968fd2;
import p000.C0552IM;
import p000.C10315bd2;
import p000.C13940xp1;
import p000.InterfaceC0601J7;
import p000.InterfaceC0943O7;
import p000.InterfaceC13238tY0;
import p000.InterfaceC13777wp1;
import p000.InterfaceC1384Ut;
import p000.TG1;
import p000.Um2;
import p000.Vc2;
import p000.WO1;
import p000.WT1;

/* renamed from: androidx.media3.exoplayer.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C1885o extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* renamed from: a */
    public final ExoPlayerImpl f21260a;

    /* renamed from: b */
    public final ConditionVariable f21261b;

    public C1885o(ExoPlayer.Builder builder) {
        ConditionVariable conditionVariable = new ConditionVariable();
        this.f21261b = conditionVariable;
        try {
            this.f21260a = new ExoPlayerImpl(builder, this);
            conditionVariable.open();
        } catch (Throwable th) {
            this.f21261b.open();
            throw th;
        }
    }

    /* renamed from: a */
    public final void m10231a() {
        this.f21261b.blockUninterruptible();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void addAnalyticsListener(InterfaceC0943O7 interfaceC0943O7) {
        m10231a();
        this.f21260a.addAnalyticsListener(interfaceC0943O7);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void addAudioOffloadListener(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        m10231a();
        this.f21260a.addAudioOffloadListener(audioOffloadListener);
    }

    @Override // androidx.media3.common.Player
    public final void addListener(Player.Listener listener) {
        m10231a();
        this.f21260a.addListener(listener);
    }

    @Override // androidx.media3.common.Player
    public final void addMediaItems(int i, List list) {
        m10231a();
        this.f21260a.addMediaItems(i, list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void addMediaSource(InterfaceC13238tY0 interfaceC13238tY0) {
        m10231a();
        this.f21260a.addMediaSource(interfaceC13238tY0);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void addMediaSources(List list) {
        m10231a();
        this.f21260a.addMediaSources(list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public final void clearAuxEffectInfo() {
        m10231a();
        this.f21260a.clearAuxEffectInfo();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final void clearCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut) {
        m10231a();
        this.f21260a.clearCameraMotionListener(interfaceC1384Ut);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final void clearVideoFrameMetadataListener(Um2 um2) {
        m10231a();
        this.f21260a.clearVideoFrameMetadataListener(um2);
    }

    @Override // androidx.media3.common.Player
    public final void clearVideoSurface() {
        m10231a();
        this.f21260a.clearVideoSurface();
    }

    @Override // androidx.media3.common.Player
    public final void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        m10231a();
        this.f21260a.clearVideoSurfaceHolder(surfaceHolder);
    }

    @Override // androidx.media3.common.Player
    public final void clearVideoSurfaceView(SurfaceView surfaceView) {
        m10231a();
        this.f21260a.clearVideoSurfaceView(surfaceView);
    }

    @Override // androidx.media3.common.Player
    public final void clearVideoTextureView(TextureView textureView) {
        m10231a();
        this.f21260a.clearVideoTextureView(textureView);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final C13940xp1 createMessage(InterfaceC13777wp1 interfaceC13777wp1) {
        m10231a();
        return this.f21260a.createMessage(interfaceC13777wp1);
    }

    @Override // androidx.media3.common.Player
    public final void decreaseDeviceVolume() {
        m10231a();
        this.f21260a.decreaseDeviceVolume();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final InterfaceC0601J7 getAnalyticsCollector() {
        m10231a();
        return this.f21260a.getAnalyticsCollector();
    }

    @Override // androidx.media3.common.Player
    public final Looper getApplicationLooper() {
        m10231a();
        return this.f21260a.getApplicationLooper();
    }

    @Override // androidx.media3.common.Player
    public final AudioAttributes getAudioAttributes() {
        m10231a();
        return this.f21260a.getAudioAttributes();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final ExoPlayer.AudioComponent getAudioComponent() {
        return this;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final C0552IM getAudioDecoderCounters() {
        m10231a();
        return this.f21260a.getAudioDecoderCounters();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Format getAudioFormat() {
        m10231a();
        return this.f21260a.getAudioFormat();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public final int getAudioSessionId() {
        m10231a();
        return this.f21260a.getAudioSessionId();
    }

    @Override // androidx.media3.common.Player
    public final Player.Commands getAvailableCommands() {
        m10231a();
        return this.f21260a.getAvailableCommands();
    }

    @Override // androidx.media3.common.Player
    public final long getBufferedPosition() {
        m10231a();
        return this.f21260a.getBufferedPosition();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Clock getClock() {
        m10231a();
        return this.f21260a.getClock();
    }

    @Override // androidx.media3.common.Player
    public final long getContentBufferedPosition() {
        m10231a();
        return this.f21260a.getContentBufferedPosition();
    }

    @Override // androidx.media3.common.Player
    public final long getContentPosition() {
        m10231a();
        return this.f21260a.getContentPosition();
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdGroupIndex() {
        m10231a();
        return this.f21260a.getCurrentAdGroupIndex();
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdIndexInAdGroup() {
        m10231a();
        return this.f21260a.getCurrentAdIndexInAdGroup();
    }

    @Override // androidx.media3.common.Player
    public final CueGroup getCurrentCues() {
        m10231a();
        return this.f21260a.getCurrentCues();
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentMediaItemIndex() {
        m10231a();
        return this.f21260a.getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentPeriodIndex() {
        m10231a();
        return this.f21260a.getCurrentPeriodIndex();
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentPosition() {
        m10231a();
        return this.f21260a.getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public final Timeline getCurrentTimeline() {
        m10231a();
        return this.f21260a.getCurrentTimeline();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Vc2 getCurrentTrackGroups() {
        m10231a();
        return this.f21260a.getCurrentTrackGroups();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final C10315bd2 getCurrentTrackSelections() {
        m10231a();
        return this.f21260a.getCurrentTrackSelections();
    }

    @Override // androidx.media3.common.Player
    public final Tracks getCurrentTracks() {
        m10231a();
        return this.f21260a.getCurrentTracks();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final ExoPlayer.DeviceComponent getDeviceComponent() {
        return this;
    }

    @Override // androidx.media3.common.Player
    public final DeviceInfo getDeviceInfo() {
        m10231a();
        return this.f21260a.getDeviceInfo();
    }

    @Override // androidx.media3.common.Player
    public final int getDeviceVolume() {
        m10231a();
        return this.f21260a.getDeviceVolume();
    }

    @Override // androidx.media3.common.Player
    public final long getDuration() {
        m10231a();
        return this.f21260a.getDuration();
    }

    @Override // androidx.media3.common.Player
    public final long getMaxSeekToPreviousPosition() {
        m10231a();
        return this.f21260a.getMaxSeekToPreviousPosition();
    }

    @Override // androidx.media3.common.Player
    public final MediaMetadata getMediaMetadata() {
        m10231a();
        return this.f21260a.getMediaMetadata();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean getPauseAtEndOfMediaItems() {
        m10231a();
        return this.f21260a.getPauseAtEndOfMediaItems();
    }

    @Override // androidx.media3.common.Player
    public final boolean getPlayWhenReady() {
        m10231a();
        return this.f21260a.getPlayWhenReady();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Looper getPlaybackLooper() {
        m10231a();
        return this.f21260a.getPlaybackLooper();
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters getPlaybackParameters() {
        m10231a();
        return this.f21260a.getPlaybackParameters();
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackState() {
        m10231a();
        return this.f21260a.getPlaybackState();
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackSuppressionReason() {
        m10231a();
        return this.f21260a.getPlaybackSuppressionReason();
    }

    @Override // androidx.media3.common.Player
    public final MediaMetadata getPlaylistMetadata() {
        m10231a();
        return this.f21260a.getPlaylistMetadata();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final ExoPlayer.PreloadConfiguration getPreloadConfiguration() {
        m10231a();
        return this.f21260a.getPreloadConfiguration();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final TG1 getRenderer(int i) {
        m10231a();
        return this.f21260a.getRenderer(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final int getRendererCount() {
        m10231a();
        return this.f21260a.getRendererCount();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final int getRendererType(int i) {
        m10231a();
        return this.f21260a.getRendererType(i);
    }

    @Override // androidx.media3.common.Player
    public final int getRepeatMode() {
        m10231a();
        return this.f21260a.getRepeatMode();
    }

    @Override // androidx.media3.common.Player
    public final long getSeekBackIncrement() {
        m10231a();
        return this.f21260a.getSeekBackIncrement();
    }

    @Override // androidx.media3.common.Player
    public final long getSeekForwardIncrement() {
        m10231a();
        return this.f21260a.getSeekForwardIncrement();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final WO1 getSeekParameters() {
        m10231a();
        return this.f21260a.getSeekParameters();
    }

    @Override // androidx.media3.common.Player
    public final boolean getShuffleModeEnabled() {
        m10231a();
        return this.f21260a.getShuffleModeEnabled();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public final boolean getSkipSilenceEnabled() {
        m10231a();
        return this.f21260a.getSkipSilenceEnabled();
    }

    @Override // androidx.media3.common.Player
    public final Size getSurfaceSize() {
        m10231a();
        return this.f21260a.getSurfaceSize();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final ExoPlayer.TextComponent getTextComponent() {
        return this;
    }

    @Override // androidx.media3.common.Player
    public final long getTotalBufferedDuration() {
        m10231a();
        return this.f21260a.getTotalBufferedDuration();
    }

    @Override // androidx.media3.common.Player
    public final TrackSelectionParameters getTrackSelectionParameters() {
        m10231a();
        return this.f21260a.getTrackSelectionParameters();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final AbstractC10968fd2 getTrackSelector() {
        m10231a();
        return this.f21260a.getTrackSelector();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final int getVideoChangeFrameRateStrategy() {
        m10231a();
        return this.f21260a.getVideoChangeFrameRateStrategy();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final ExoPlayer.VideoComponent getVideoComponent() {
        return this;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final C0552IM getVideoDecoderCounters() {
        m10231a();
        return this.f21260a.getVideoDecoderCounters();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Format getVideoFormat() {
        m10231a();
        return this.f21260a.getVideoFormat();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final int getVideoScalingMode() {
        m10231a();
        return this.f21260a.getVideoScalingMode();
    }

    @Override // androidx.media3.common.Player
    public final VideoSize getVideoSize() {
        m10231a();
        return this.f21260a.getVideoSize();
    }

    @Override // androidx.media3.common.Player
    public final float getVolume() {
        m10231a();
        return this.f21260a.getVolume();
    }

    @Override // androidx.media3.common.Player
    public final void increaseDeviceVolume() {
        m10231a();
        this.f21260a.increaseDeviceVolume();
    }

    @Override // androidx.media3.common.Player
    public final boolean isDeviceMuted() {
        m10231a();
        return this.f21260a.isDeviceMuted();
    }

    @Override // androidx.media3.common.Player
    public final boolean isLoading() {
        m10231a();
        return this.f21260a.isLoading();
    }

    @Override // androidx.media3.common.Player
    public final boolean isPlayingAd() {
        m10231a();
        return this.f21260a.isPlayingAd();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isReleased() {
        return this.f21260a.isReleased();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isSleepingForOffload() {
        m10231a();
        return this.f21260a.isSleepingForOffload();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isTunnelingEnabled() {
        m10231a();
        return this.f21260a.isTunnelingEnabled();
    }

    @Override // androidx.media3.common.Player
    public final void moveMediaItems(int i, int i2, int i3) {
        m10231a();
        this.f21260a.moveMediaItems(i, i2, i3);
    }

    @Override // androidx.media3.common.Player
    public final void prepare() {
        m10231a();
        this.f21260a.prepare();
    }

    @Override // androidx.media3.common.Player
    public final void release() {
        m10231a();
        this.f21260a.release();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void removeAnalyticsListener(InterfaceC0943O7 interfaceC0943O7) {
        m10231a();
        this.f21260a.removeAnalyticsListener(interfaceC0943O7);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void removeAudioOffloadListener(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        m10231a();
        this.f21260a.removeAudioOffloadListener(audioOffloadListener);
    }

    @Override // androidx.media3.common.Player
    public final void removeListener(Player.Listener listener) {
        m10231a();
        this.f21260a.removeListener(listener);
    }

    @Override // androidx.media3.common.Player
    public final void removeMediaItems(int i, int i2) {
        m10231a();
        this.f21260a.removeMediaItems(i, i2);
    }

    @Override // androidx.media3.common.Player
    public final void replaceMediaItems(int i, int i2, List list) {
        m10231a();
        this.f21260a.replaceMediaItems(i, i2, list);
    }

    @Override // androidx.media3.common.BasePlayer
    public final void seekTo(int i, long j, int i2, boolean z) {
        m10231a();
        this.f21260a.seekTo(i, j, i2, z);
    }

    @Override // androidx.media3.common.Player
    public final void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        m10231a();
        this.f21260a.setAudioAttributes(audioAttributes, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public final void setAudioSessionId(int i) {
        m10231a();
        this.f21260a.setAudioSessionId(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public final void setAuxEffectInfo(AuxEffectInfo auxEffectInfo) {
        m10231a();
        this.f21260a.setAuxEffectInfo(auxEffectInfo);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final void setCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut) {
        m10231a();
        this.f21260a.setCameraMotionListener(interfaceC1384Ut);
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceMuted(boolean z) {
        m10231a();
        this.f21260a.setDeviceMuted(z);
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceVolume(int i) {
        m10231a();
        this.f21260a.setDeviceVolume(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setForegroundMode(boolean z) {
        m10231a();
        this.f21260a.setForegroundMode(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setHandleAudioBecomingNoisy(boolean z) {
        m10231a();
        this.f21260a.setHandleAudioBecomingNoisy(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        m10231a();
        this.f21260a.setImageOutput(imageOutput);
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list, boolean z) {
        m10231a();
        this.f21260a.setMediaItems(list, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0) {
        m10231a();
        this.f21260a.setMediaSource(interfaceC13238tY0);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setMediaSources(List list) {
        m10231a();
        this.f21260a.setMediaSources(list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setPauseAtEndOfMediaItems(boolean z) {
        m10231a();
        this.f21260a.setPauseAtEndOfMediaItems(z);
    }

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(boolean z) {
        m10231a();
        this.f21260a.setPlayWhenReady(z);
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        m10231a();
        this.f21260a.setPlaybackParameters(playbackParameters);
    }

    @Override // androidx.media3.common.Player
    public final void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        m10231a();
        this.f21260a.setPlaylistMetadata(mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setPreferredAudioDevice(AudioDeviceInfo audioDeviceInfo) {
        m10231a();
        this.f21260a.setPreferredAudioDevice(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setPreloadConfiguration(ExoPlayer.PreloadConfiguration preloadConfiguration) {
        m10231a();
        this.f21260a.setPreloadConfiguration(preloadConfiguration);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setPriority(int i) {
        m10231a();
        this.f21260a.setPriority(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setPriorityTaskManager(PriorityTaskManager priorityTaskManager) {
        m10231a();
        this.f21260a.setPriorityTaskManager(priorityTaskManager);
    }

    @Override // androidx.media3.common.Player
    public final void setRepeatMode(int i) {
        m10231a();
        this.f21260a.setRepeatMode(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setSeekParameters(WO1 wo1) {
        m10231a();
        this.f21260a.setSeekParameters(wo1);
    }

    @Override // androidx.media3.common.Player
    public final void setShuffleModeEnabled(boolean z) {
        m10231a();
        this.f21260a.setShuffleModeEnabled(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setShuffleOrder(WT1 wt1) {
        m10231a();
        this.f21260a.setShuffleOrder(wt1);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public final void setSkipSilenceEnabled(boolean z) {
        m10231a();
        this.f21260a.setSkipSilenceEnabled(z);
    }

    @Override // androidx.media3.common.Player
    public final void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        m10231a();
        this.f21260a.setTrackSelectionParameters(trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final void setVideoChangeFrameRateStrategy(int i) {
        m10231a();
        this.f21260a.setVideoChangeFrameRateStrategy(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setVideoEffects(List list) {
        m10231a();
        this.f21260a.setVideoEffects(list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final void setVideoFrameMetadataListener(Um2 um2) {
        m10231a();
        this.f21260a.setVideoFrameMetadataListener(um2);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public final void setVideoScalingMode(int i) {
        m10231a();
        this.f21260a.setVideoScalingMode(i);
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurface(Surface surface) {
        m10231a();
        this.f21260a.setVideoSurface(surface);
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        m10231a();
        this.f21260a.setVideoSurfaceHolder(surfaceHolder);
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurfaceView(SurfaceView surfaceView) {
        m10231a();
        this.f21260a.setVideoSurfaceView(surfaceView);
    }

    @Override // androidx.media3.common.Player
    public final void setVideoTextureView(TextureView textureView) {
        m10231a();
        this.f21260a.setVideoTextureView(textureView);
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(float f) {
        m10231a();
        this.f21260a.setVolume(f);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setWakeMode(int i) {
        m10231a();
        this.f21260a.setWakeMode(i);
    }

    @Override // androidx.media3.common.Player
    public final void stop() {
        m10231a();
        this.f21260a.stop();
    }

    @Override // androidx.media3.common.Player
    public final ExoPlaybackException getPlayerError() {
        m10231a();
        return this.f21260a.getPlayerError();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void addMediaSource(int i, InterfaceC13238tY0 interfaceC13238tY0) {
        m10231a();
        this.f21260a.addMediaSource(i, interfaceC13238tY0);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void addMediaSources(int i, List list) {
        m10231a();
        this.f21260a.addMediaSources(i, list);
    }

    @Override // androidx.media3.common.Player
    public final void clearVideoSurface(Surface surface) {
        m10231a();
        this.f21260a.clearVideoSurface(surface);
    }

    @Override // androidx.media3.common.Player
    public final void decreaseDeviceVolume(int i) {
        m10231a();
        this.f21260a.decreaseDeviceVolume(i);
    }

    @Override // androidx.media3.common.Player
    public final void increaseDeviceVolume(int i) {
        m10231a();
        this.f21260a.increaseDeviceVolume(i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void prepare(InterfaceC13238tY0 interfaceC13238tY0) {
        m10231a();
        this.f21260a.prepare(interfaceC13238tY0);
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceMuted(boolean z, int i) {
        m10231a();
        this.f21260a.setDeviceMuted(z, i);
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceVolume(int i, int i2) {
        m10231a();
        this.f21260a.setDeviceVolume(i, i2);
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list, int i, long j) {
        m10231a();
        this.f21260a.setMediaItems(list, i, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0, boolean z) {
        m10231a();
        this.f21260a.setMediaSource(interfaceC13238tY0, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setMediaSources(List list, boolean z) {
        m10231a();
        this.f21260a.setMediaSources(list, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void prepare(InterfaceC13238tY0 interfaceC13238tY0, boolean z, boolean z2) {
        m10231a();
        this.f21260a.prepare(interfaceC13238tY0, z, z2);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0, long j) {
        m10231a();
        this.f21260a.setMediaSource(interfaceC13238tY0, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setMediaSources(List list, int i, long j) {
        m10231a();
        this.f21260a.setMediaSources(list, i, j);
    }
}
