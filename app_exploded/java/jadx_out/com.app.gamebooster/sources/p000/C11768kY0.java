package p000;

import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import java.util.HashMap;

/* renamed from: kY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11768kY0 implements InterfaceC0943O7 {

    /* renamed from: A */
    public boolean f50949A;

    /* renamed from: a */
    public final Context f50950a;

    /* renamed from: b */
    public final C8099sP f50951b;

    /* renamed from: c */
    public final PlaybackSession f50952c;

    /* renamed from: i */
    public String f50958i;

    /* renamed from: j */
    public PlaybackMetrics.Builder f50959j;

    /* renamed from: k */
    public int f50960k;

    /* renamed from: n */
    public PlaybackException f50963n;

    /* renamed from: o */
    public C0473H9 f50964o;

    /* renamed from: p */
    public C0473H9 f50965p;

    /* renamed from: q */
    public C0473H9 f50966q;

    /* renamed from: r */
    public Format f50967r;

    /* renamed from: s */
    public Format f50968s;

    /* renamed from: t */
    public Format f50969t;

    /* renamed from: u */
    public boolean f50970u;

    /* renamed from: v */
    public int f50971v;

    /* renamed from: w */
    public boolean f50972w;

    /* renamed from: x */
    public int f50973x;

    /* renamed from: y */
    public int f50974y;

    /* renamed from: z */
    public int f50975z;

    /* renamed from: e */
    public final Timeline.Window f50954e = new Timeline.Window();

    /* renamed from: f */
    public final Timeline.Period f50955f = new Timeline.Period();

    /* renamed from: h */
    public final HashMap f50957h = new HashMap();

    /* renamed from: g */
    public final HashMap f50956g = new HashMap();

    /* renamed from: d */
    public final long f50953d = SystemClock.elapsedRealtime();

    /* renamed from: l */
    public int f50961l = 0;

    /* renamed from: m */
    public int f50962m = 0;

    public C11768kY0(Context context, PlaybackSession playbackSession) {
        this.f50950a = context.getApplicationContext();
        this.f50952c = playbackSession;
        C8099sP c8099sP = new C8099sP();
        this.f50951b = c8099sP;
        c8099sP.f56973d = this;
    }

    /* renamed from: a */
    public final boolean m32004a(C0473H9 c0473h9) {
        String str;
        if (c0473h9 == null) {
            return false;
        }
        String str2 = (String) c0473h9.f5505d;
        C8099sP c8099sP = this.f50951b;
        synchronized (c8099sP) {
            str = c8099sP.f56975f;
        }
        return str2.equals(str);
    }

    /* renamed from: b */
    public final void m32005b() {
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.f50959j;
        if (builder != null && this.f50949A) {
            builder.setAudioUnderrunCount(this.f50975z);
            this.f50959j.setVideoFramesDropped(this.f50973x);
            this.f50959j.setVideoFramesPlayed(this.f50974y);
            Long l = (Long) this.f50956g.get(this.f50958i);
            this.f50959j.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.f50957h.get(this.f50958i);
            this.f50959j.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.f50959j.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            PlaybackSession playbackSession = this.f50952c;
            build = this.f50959j.build();
            playbackSession.reportPlaybackMetrics(build);
        }
        this.f50959j = null;
        this.f50958i = null;
        this.f50975z = 0;
        this.f50973x = 0;
        this.f50974y = 0;
        this.f50967r = null;
        this.f50968s = null;
        this.f50969t = null;
        this.f50949A = false;
    }

    /* renamed from: c */
    public final void m32006c(Timeline timeline, C12912rY0 c12912rY0) {
        int indexOfPeriod;
        int i;
        PlaybackMetrics.Builder builder = this.f50959j;
        if (c12912rY0 == null || (indexOfPeriod = timeline.getIndexOfPeriod(c12912rY0.f56196a)) == -1) {
            return;
        }
        Timeline.Period period = this.f50955f;
        timeline.getPeriod(indexOfPeriod, period);
        int i2 = period.windowIndex;
        Timeline.Window window = this.f50954e;
        timeline.getWindow(i2, window);
        MediaItem.LocalConfiguration localConfiguration = window.mediaItem.localConfiguration;
        if (localConfiguration == null) {
            i = 0;
        } else {
            int inferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(localConfiguration.uri, localConfiguration.mimeType);
            i = inferContentTypeForUriAndMimeType != 0 ? inferContentTypeForUriAndMimeType != 1 ? inferContentTypeForUriAndMimeType != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (window.durationUs != C1848C.TIME_UNSET && !window.isPlaceholder && !window.isDynamic && !window.isLive()) {
            builder.setMediaDurationMillis(window.getDurationMs());
        }
        builder.setPlaybackType(window.isLive() ? 2 : 1);
        this.f50949A = true;
    }

    /* renamed from: d */
    public final void m32007d(C0877N7 c0877n7, String str) {
        C12912rY0 c12912rY0 = c0877n7.f9914d;
        if ((c12912rY0 == null || !c12912rY0.m33837b()) && str.equals(this.f50958i)) {
            m32005b();
        }
        this.f50956g.remove(str);
        this.f50957h.remove(str);
    }

    /* renamed from: e */
    public final void m32008e(int i, long j, Format format, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis;
        TrackChangeEvent build;
        int i3;
        timeSinceCreatedMillis = AbstractC11442iY0.m30329k(i).setTimeSinceCreatedMillis(j - this.f50953d);
        if (format != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = format.containerMimeType;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = format.sampleMimeType;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = format.codecs;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = format.bitrate;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = format.width;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = format.height;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = format.channelCount;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = format.sampleRate;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = format.language;
            if (str4 != null) {
                String[] split = Util.split(str4, "-");
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = format.frameRate;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f50949A = true;
        PlaybackSession playbackSession = this.f50952c;
        build = timeSinceCreatedMillis.build();
        playbackSession.reportTrackChangeEvent(build);
    }
}
