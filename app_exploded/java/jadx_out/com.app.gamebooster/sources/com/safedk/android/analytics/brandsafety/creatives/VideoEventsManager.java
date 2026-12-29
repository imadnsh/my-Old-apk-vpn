package com.safedk.android.analytics.brandsafety.creatives;

import android.net.Uri;
import android.view.View;
import androidx.media3.common.MediaItem;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.video.VideoSize;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5629p;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class VideoEventsManager {

    /* renamed from: a */
    static final String f39434a = "VideoEventsManager";

    /* renamed from: b */
    static final Map<String, View> f39435b = new HashMap();

    /* renamed from: c */
    static final Map<String, String> f39436c = new HashMap();

    /* renamed from: d */
    static final Map<String, Player.Listener> f39437d = new HashMap();

    /* renamed from: e */
    static final Map<String, Boolean> f39438e = new HashMap();

    /* renamed from: f */
    private static final Set<String> f39439f = new HashSet(Arrays.asList("android.view.TextureView", "android.view.SurfaceView", "android.view.Surface", "com.yandex.div.core.player.DivPlayerView", "yads.r52"));

    public static void onPlayerPlay(String sdkPackageName, Object player, String originatedBy) {
        try {
            if (SafeDK.m25067ad()) {
                View view = null;
                Logger.m26788d(f39434a, "onExoPlayerPlay started, sdk : ", sdkPackageName, " , player : ", player, ", originatedBy = ", originatedBy, ", isExoPlayer2Player ? ", Boolean.valueOf(m25984b(player)), ", isExoPlayer2PlayerView ? ", Boolean.valueOf(m25987e(player)));
                if (!m25984b(player) && !m25987e(player) && !m25985c(player)) {
                    if (m25981a(player) || m25985c(player)) {
                        m25983b(sdkPackageName, player, true);
                        return;
                    }
                    return;
                }
                if (m25987e(player)) {
                    Logger.m26788d(f39434a, "onExoPlayerPlay styledPlayerView MediaItems : ", Integer.valueOf(((StyledPlayerView) player).getPlayer().getMediaItemCount()));
                    view = (View) player;
                } else if (m25984b(player)) {
                    if (f39435b.containsKey(BrandSafetyUtils.m25366a(player))) {
                        view = f39435b.get(BrandSafetyUtils.m25366a(player));
                    } else {
                        Logger.m26788d(f39434a, "onExoPlayerPlay styledPlayerView cannot find view");
                    }
                } else if (m25986d(player) || m25985c(player)) {
                    m25983b(sdkPackageName, player, true);
                }
                Logger.m26788d(f39434a, "onExoPlayerPlay styledPlayerView view is  : ", view);
            }
        } catch (Throwable th) {
            Logger.m26788d(f39434a, "Exception in onExoPlayerPlay : ", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25982b(String str, Player player, View view) {
        Uri m25972a = m25972a(player);
        Logger.m26788d(f39434a, "attempt to match ad, sdkPackageName : ", str, ", exoplayer 2 player obj : ", player, " uri is ", m25972a);
        if (m25972a != null) {
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
            if (m25939j != null) {
                CreativeInfo mo25769a = m25939j.mo25769a(m25972a);
                if (mo25769a != null && view != null && SafeDK.getInstance() != null && SafeDK.getInstance().m25152z() != null) {
                    mo25769a.m26364b(BrandSafetyUtils.m25366a(view), view.getClass().getName());
                    mo25769a.m26413u(CreativeInfo.f40182k);
                    C5629p c5629p = new C5629p(mo25769a, CreativeInfo.f40182k, null, m25972a.toString());
                    SafeDK.getInstance().m25152z().mo25318a(c5629p);
                    Logger.m26787d(f39434a, Logger.FeatureTag.CI_MATCHING, "attempt to match ad, CI set , matchingInfo : ", c5629p);
                    return;
                }
                return;
            }
            Logger.m26788d(f39434a, "attempt to match ad, no discovery class found for ", str);
            return;
        }
        Logger.m26788d(f39434a, "attempt to match ad, Uri is null. skipping");
    }

    /* renamed from: a */
    public static void m25979a(String str, Object obj, Object obj2, String str2) {
        MediaItem mediaItem;
        try {
            if (SafeDK.m25067ad()) {
                Logger.m26788d(f39434a, "onPlayerSetMediaItem started, sdk : ", str, ",player : ", obj, ", mediaItem : ", obj2, ", originatedBy : ", str2);
                String str3 = null;
                if (obj2.getClass().getCanonicalName().equals("com.google.android.exoplayer2.MediaItem")) {
                    com.google.android.exoplayer2.MediaItem mediaItem2 = (com.google.android.exoplayer2.MediaItem) obj2;
                    if (mediaItem2 != null && mediaItem2.localConfiguration != null && mediaItem2.localConfiguration.uri != null) {
                        str3 = mediaItem2.localConfiguration.uri.toString();
                    }
                } else if (obj2.getClass().getCanonicalName().equals("androidx.media3.common.MediaItem") && (mediaItem = (MediaItem) obj2) != null && mediaItem.localConfiguration != null) {
                    str3 = mediaItem.localConfiguration.uri.toString();
                }
                Logger.m26788d(f39434a, "onPlayerSetMediaItem  mediaItem uri : ", str3);
                synchronized (f39436c) {
                    f39436c.put(BrandSafetyUtils.m25366a(obj), str3);
                }
            }
        } catch (Throwable th) {
            Logger.m26788d(f39434a, "Exception in onPlayerSetMediaItem : ", th.getMessage(), th);
        }
    }

    public static void onPlayerStop(String sdkPackageName, Object player, String originatedBy) {
        try {
            if (SafeDK.m25067ad()) {
                Logger.m26788d(f39434a, "onExoPlayerStop started, sdk : ", sdkPackageName, ",player : ", player);
                m25983b(sdkPackageName, player, false);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39434a, "onPlayerStop exception", th);
        }
    }

    /* renamed from: a */
    public static void m25978a(String str, Object obj, View view, String str2) {
        if (SafeDK.m25067ad()) {
            Logger.m26788d(f39434a, "onExoPlayerSetPlayer started, sdk : ", str, ",player : ", obj, ", view : ", view, ", viewToPlayerMap : ", f39435b);
            if (obj == null) {
                String m25973a = m25973a(view);
                if (SafeDK.getInstance() != null && SafeDK.getInstance().m25152z() != null) {
                    SafeDK.getInstance().m25152z().mo25321a(str, BrandSafetyUtils.m25366a(view), true, f39434a);
                }
                Logger.m26788d(f39434a, "ExoPlayer2Listener onIsPlayingChanged videoCompleted triggered , value = true");
                m25976a(m25973a);
                return;
            }
            synchronized (f39435b) {
                f39435b.put(BrandSafetyUtils.m25366a(obj), view);
            }
            if (m25984b(obj)) {
                Player player = (Player) obj;
                ExoPlayer2Listener exoPlayer2Listener = new ExoPlayer2Listener(str, player);
                player.addListener(exoPlayer2Listener);
                m25975a(player, exoPlayer2Listener);
            }
        }
    }

    /* renamed from: a */
    private static void m25975a(Player player, Player.Listener listener) {
        if (!f39437d.containsValue(listener)) {
            synchronized (f39437d) {
                f39437d.put(BrandSafetyUtils.m25366a(player), listener);
            }
            Logger.m26788d(f39434a, "storePlayerListener added a listener");
        }
    }

    /* renamed from: a */
    private static String m25974a(Player.Listener listener) {
        if (f39437d.containsValue(listener)) {
            synchronized (f39437d) {
                for (Map.Entry<String, Player.Listener> entry : f39437d.entrySet()) {
                    if (entry.getValue().equals(listener)) {
                        return entry.getKey();
                    }
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m25973a(View view) {
        if (f39435b.containsValue(view)) {
            synchronized (f39435b) {
                for (Map.Entry<String, View> entry : f39435b.entrySet()) {
                    if (entry.getValue().equals(view)) {
                        return entry.getKey();
                    }
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m25981a(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj.getClass().getCanonicalName().startsWith("androidx.media3.exoplayer.ExoPlayer");
    }

    /* renamed from: b */
    private static boolean m25984b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Class.forName("com.google.android.exoplayer2.ExoPlayer", false, obj.getClass().getClassLoader()).isInstance(obj);
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m25985c(Object obj) {
        if (obj == null) {
            return false;
        }
        return C5599a.m25988a(obj);
    }

    /* renamed from: d */
    private static boolean m25986d(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Class.forName("androidx.media3.common.Player", false, obj.getClass().getClassLoader()).isInstance(obj);
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    /* renamed from: e */
    private static boolean m25987e(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Class.forName("com.google.android.exoplayer2.ui.StyledPlayerView", false, obj.getClass().getClassLoader()).isInstance(obj);
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    /* renamed from: a */
    public static Uri m25972a(Player player) {
        Uri uri;
        Logger.m26788d(f39434a, "getCurrentlyPlayingUri started , playerOrView : ", player);
        com.google.android.exoplayer2.MediaItem currentMediaItem = player.getCurrentMediaItem();
        if (currentMediaItem != null) {
            MediaItem.LocalConfiguration localConfiguration = currentMediaItem.localConfiguration;
            if (localConfiguration != null) {
                uri = localConfiguration.uri;
            } else if (currentMediaItem.playbackProperties != null) {
                uri = currentMediaItem.playbackProperties.uri;
            } else {
                uri = null;
            }
            Logger.m26788d(f39434a, "getCurrentlyPlayingUri , uri found : ", uri);
            if (uri != null || uri.toString().length() > 5) {
                return uri;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m25976a(String str) {
        Logger.m26788d(f39434a, "clearRefs started, playerAddress = ", str);
        synchronized (f39435b) {
            f39435b.remove(str);
        }
        synchronized (f39436c) {
            f39436c.remove(str);
        }
        synchronized (f39437d) {
            f39437d.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25983b(String str, Object obj, boolean z) {
        boolean z2;
        if (str.equals(C5666h.f41186y) && !z) {
            Logger.m26788d(f39434a, "onPlayStatusChanged yandex. Skipping.");
            return;
        }
        String m25366a = BrandSafetyUtils.m25366a(obj);
        if (!f39438e.containsKey(m25366a) || z != f39438e.get(m25366a).booleanValue()) {
            synchronized (f39438e) {
                f39438e.put(m25366a, Boolean.valueOf(z));
            }
            Logger.m26788d(f39434a, "onPlayStatusChanged player added to playerPlayState, playerAddress : ", m25366a);
            z2 = true;
        } else {
            z2 = false;
        }
        String m25366a2 = BrandSafetyUtils.m25366a(f39435b.get(m25366a));
        if (z2 && SafeDK.getInstance() != null) {
            if (SafeDK.getInstance().m25152z() != null) {
                SafeDK.getInstance().m25152z().mo25321a(str, m25366a2, !z, f39434a);
            }
            if (SafeDK.getInstance().m25090B() != null) {
                SafeDK.getInstance().m25090B().mo25321a(str, m25366a2, !z, f39434a);
            }
            Logger.m26788d(f39434a, "onPlayStatusChanged videoCompleted invoked, isVideoCompleted = ", Boolean.valueOf(!z));
        }
    }

    public static class ExoPlayer2Listener implements Player.Listener {
        private Player player;
        private String sdkPackageName;

        public ExoPlayer2Listener(String sdkPackageName, Player player) {
            this.sdkPackageName = null;
            this.player = null;
            this.sdkPackageName = sdkPackageName;
            this.player = player;
        }

        private ExoPlayer2Listener() {
            this.sdkPackageName = null;
            this.player = null;
        }

        public void onEvents(Player player, Player.Events events) {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onEvents started, player :  ", player, ", events : ", eventsToString(events));
        }

        public void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        }

        public void onAudioSessionIdChanged(int audioSessionId) {
        }

        public void onAvailableCommandsChanged(Player.Commands availableCommands) {
        }

        public void onCues(CueGroup cueGroup) {
        }

        public void onCues(List<Cue> cues) {
        }

        public void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        }

        public void onDeviceVolumeChanged(int volume, boolean muted) {
        }

        public void onIsLoadingChanged(boolean isLoading) {
        }

        public void onLoadingChanged(boolean isLoading) {
        }

        public void onMaxSeekToPreviousPositionChanged(long maxSeekToPreviousPositionMs) {
        }

        public void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        }

        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        }

        public void onPlaybackSuppressionReasonChanged(int playbackSuppressionReason) {
        }

        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
        }

        public void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        }

        public void onPositionDiscontinuity(Player.PositionInfo oldPosition, Player.PositionInfo newPosition, int reason) {
        }

        public void onPositionDiscontinuity(int reason) {
        }

        public void onRenderedFirstFrame() {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onRenderedFirstFrame started");
            VideoEventsManager.m25982b(this.sdkPackageName, this.player, VideoEventsManager.f39435b.get(BrandSafetyUtils.m25366a(this.player)));
        }

        public void onRepeatModeChanged(int repeatMode) {
        }

        public void onSeekBackIncrementChanged(long seekBackIncrementMs) {
        }

        public void onSeekForwardIncrementChanged(long seekForwardIncrementMs) {
        }

        public void onShuffleModeEnabledChanged(boolean shuffleModeEnabled) {
        }

        public void onSkipSilenceEnabledChanged(boolean skipSilenceEnabled) {
        }

        public void onSurfaceSizeChanged(int width, int height) {
        }

        public void onTimelineChanged(Timeline timeline, int reason) {
        }

        public void onTrackSelectionParametersChanged(TrackSelectionParameters parameters) {
        }

        public void onVideoSizeChanged(VideoSize videoSize) {
            Logger.m26788d(VideoEventsManager.f39434a, "onVideoSizeChanged started, videoSize : ", Integer.valueOf(videoSize.height), " , ", Integer.valueOf(videoSize.width));
        }

        public void onVolumeChanged(float volume) {
        }

        public void onIsPlayingChanged(boolean isPlaying) {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onIsPlayingChanged started, isPlaying :  ", Boolean.valueOf(isPlaying));
            VideoEventsManager.m25983b(this.sdkPackageName, this.player, isPlaying);
        }

        public void onMediaItemTransition(com.google.android.exoplayer2.MediaItem mediaItem, int reason) {
        }

        public void onMetadata(Metadata metadata) {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onMetadata started, metadata :  ", metadata);
        }

        public void onPlaybackStateChanged(int playbackState) {
        }

        public void onPlayerError(PlaybackException error) {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onPlayerError started, error :  ", Integer.valueOf(error.errorCode), " , ", error.getErrorCodeName(), " , ", error.getMessage(), error.getCause());
        }

        public void onPlayerErrorChanged(PlaybackException error) {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onPlayerErrorChanged started, error :  ", Integer.valueOf(error.errorCode), " , ", error.getErrorCodeName(), " , ", error.getMessage(), error.getCause());
        }

        public void onPlayWhenReadyChanged(boolean playWhenReady, int reason) {
        }

        public void onTracksChanged(Tracks tracks) {
            Logger.m26788d(VideoEventsManager.f39434a, "ExoPlayer2Listener onTracksChanged started, tracks :  ", tracks);
        }

        public void onSeekProcessed() {
        }

        public static String eventsToString(Player.Events events) {
            if (events == null) {
                return "null";
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < events.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(eventToName(events.get(i)));
            }
            return sb.toString();
        }

        private static String eventToName(int e) {
            if (e != 20) {
                switch (e) {
                    case 0:
                        return "TIMELINE_CHANGED";
                    case 1:
                        return "MEDIA_ITEM_TRANSITION";
                    case 2:
                        return "TRACKS_CHANGED";
                    case 3:
                        return "IS_LOADING_CHANGED";
                    case 4:
                        return "PLAYBACK_STATE_CHANGED";
                    case 5:
                        return "PLAY_WHEN_READY_CHANGED";
                    case 6:
                        return "PLAYBACK_SUPPRESSION_REASON_CHANGED";
                    case 7:
                        return "IS_PLAYING_CHANGED";
                    case 8:
                        return "REPEAT_MODE_CHANGED";
                    case 9:
                        return "SHUFFLE_MODE_ENABLED_CHANGED";
                    case 10:
                        return "PLAYER_ERROR";
                    case 11:
                        return "POSITION_DISCONTINUITY";
                    case 12:
                        return "PLAYBACK_PARAMETERS_CHANGED";
                    case 13:
                        return "AVAILABLE_COMMANDS_CHANGED";
                    case 14:
                        return "MEDIA_METADATA_CHANGED";
                    case 15:
                        return "PLAYLIST_METADATA_CHANGED";
                    case 16:
                        return "SEEK_BACK_INCREMENT_CHANGED";
                    case 17:
                        return "SEEK_FORWARD_INCREMENT_CHANGED";
                    default:
                        switch (e) {
                            case 24:
                                return "SURFACE_SIZE_CHANGED";
                            case 25:
                                return "VIDEO_SIZE_CHANGED";
                            case 26:
                                return "RENDERED_FIRST_FRAME";
                            case 27:
                                return "CUES";
                            case 28:
                                return "METADATA";
                            case 29:
                                return "DEVICE_INFO_CHANGED";
                            case 30:
                                return "DEVICE_VOLUME_CHANGED";
                            default:
                                return "UNKNOWN(" + e + ")";
                        }
                }
            }
            return "AUDIO_ATTRIBUTES_CHANGED";
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.VideoEventsManager$a */
    public static final class C5599a {

        /* renamed from: a */
        private static final Set<String> f39440a = new HashSet(Arrays.asList("android.view.TextureView", "android.view.SurfaceView", "android.view.Surface", "android.view.SurfaceHolder", "android.graphics.SurfaceTexture", "android.widget.VideoView", "android.media.MediaPlayer", "android.media.MediaCodec", "com.google.android.exoplayer2.Player", "com.google.android.exoplayer2.SimpleExoPlayer", "com.yandex.div.core.player.DivPlayerView"));

        /* renamed from: b */
        private static final int f39441b = 4;

        /* renamed from: c */
        private static final int f39442c = 512;

        /* renamed from: a */
        public static boolean m25988a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return m25989a(obj, 0, new IdentityHashMap(), new AtomicInteger(512));
            } catch (Throwable th) {
                return false;
            }
        }

        /* renamed from: a */
        private static boolean m25989a(Object obj, int i, IdentityHashMap<Object, Boolean> identityHashMap, AtomicInteger atomicInteger) {
            if (obj == null || i > 4 || atomicInteger.decrementAndGet() < 0 || identityHashMap.containsKey(obj)) {
                return false;
            }
            identityHashMap.put(obj, Boolean.TRUE);
            Class<?> cls = obj.getClass();
            if (f39440a.contains(cls.getName())) {
                return true;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    if (m25989a(it.next(), i + 1, identityHashMap, atomicInteger)) {
                        return true;
                    }
                }
                return false;
            }
            if (cls.isArray()) {
                int length = Array.getLength(obj);
                for (int i2 = 0; i2 < length; i2++) {
                    if (m25989a(Array.get(obj, i2), i + 1, identityHashMap, atomicInteger)) {
                        return true;
                    }
                }
                return false;
            }
            while (cls != null && cls != Object.class) {
                try {
                    for (Field field : cls.getDeclaredFields()) {
                        if (!Modifier.isStatic(field.getModifiers())) {
                            try {
                                field.setAccessible(true);
                                Object obj2 = field.get(obj);
                                if (obj2 != null) {
                                    String name = obj2.getClass().getName();
                                    if (f39440a.contains(name)) {
                                        return true;
                                    }
                                    if (m25990a(name) && m25989a(obj2, i + 1, identityHashMap, atomicInteger)) {
                                        return true;
                                    }
                                }
                            } catch (Throwable th) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                }
                cls = cls.getSuperclass();
            }
            return false;
        }

        /* renamed from: a */
        private static boolean m25990a(String str) {
            return str.startsWith("yads.") || str.startsWith("com.yandex.") || str.startsWith("android.view.") || str.startsWith("android.widget.");
        }
    }
}
