package p000;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.List;

/* renamed from: Yo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9979Yo1 {

    /* renamed from: u */
    public static final C12912rY0 f18824u = new C12912rY0(new Object());

    /* renamed from: a */
    public final Timeline f18825a;

    /* renamed from: b */
    public final C12912rY0 f18826b;

    /* renamed from: c */
    public final long f18827c;

    /* renamed from: d */
    public final long f18828d;

    /* renamed from: e */
    public final int f18829e;

    /* renamed from: f */
    public final ExoPlaybackException f18830f;

    /* renamed from: g */
    public final boolean f18831g;

    /* renamed from: h */
    public final Vc2 f18832h;

    /* renamed from: i */
    public final C11131gd2 f18833i;

    /* renamed from: j */
    public final List f18834j;

    /* renamed from: k */
    public final C12912rY0 f18835k;

    /* renamed from: l */
    public final boolean f18836l;

    /* renamed from: m */
    public final int f18837m;

    /* renamed from: n */
    public final int f18838n;

    /* renamed from: o */
    public final PlaybackParameters f18839o;

    /* renamed from: p */
    public final boolean f18840p;

    /* renamed from: q */
    public volatile long f18841q;

    /* renamed from: r */
    public volatile long f18842r;

    /* renamed from: s */
    public volatile long f18843s;

    /* renamed from: t */
    public volatile long f18844t;

    public C9979Yo1(Timeline timeline, C12912rY0 c12912rY0, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, Vc2 vc2, C11131gd2 c11131gd2, List list, C12912rY0 c12912rY02, boolean z2, int i2, int i3, PlaybackParameters playbackParameters, long j3, long j4, long j5, long j6, boolean z3) {
        this.f18825a = timeline;
        this.f18826b = c12912rY0;
        this.f18827c = j;
        this.f18828d = j2;
        this.f18829e = i;
        this.f18830f = exoPlaybackException;
        this.f18831g = z;
        this.f18832h = vc2;
        this.f18833i = c11131gd2;
        this.f18834j = list;
        this.f18835k = c12912rY02;
        this.f18836l = z2;
        this.f18837m = i2;
        this.f18838n = i3;
        this.f18839o = playbackParameters;
        this.f18841q = j3;
        this.f18842r = j4;
        this.f18843s = j5;
        this.f18844t = j6;
        this.f18840p = z3;
    }

    /* renamed from: i */
    public static C9979Yo1 m8683i(C11131gd2 c11131gd2) {
        Timeline timeline = Timeline.EMPTY;
        Vc2 vc2 = Vc2.f16373d;
        C11081gG1 c11081gG1 = C11081gG1.f45491e;
        PlaybackParameters playbackParameters = PlaybackParameters.DEFAULT;
        C12912rY0 c12912rY0 = f18824u;
        return new C9979Yo1(timeline, c12912rY0, C1848C.TIME_UNSET, 0L, 1, null, false, vc2, c11131gd2, c11081gG1, c12912rY0, false, 1, 0, playbackParameters, 0L, 0L, 0L, 0L, false);
    }

    /* renamed from: a */
    public final C9979Yo1 m8684a() {
        return new C9979Yo1(this.f18825a, this.f18826b, this.f18827c, this.f18828d, this.f18829e, this.f18830f, this.f18831g, this.f18832h, this.f18833i, this.f18834j, this.f18835k, this.f18836l, this.f18837m, this.f18838n, this.f18839o, this.f18841q, this.f18842r, m8692j(), SystemClock.elapsedRealtime(), this.f18840p);
    }

    /* renamed from: b */
    public final C9979Yo1 m8685b(C12912rY0 c12912rY0) {
        return new C9979Yo1(this.f18825a, this.f18826b, this.f18827c, this.f18828d, this.f18829e, this.f18830f, this.f18831g, this.f18832h, this.f18833i, this.f18834j, c12912rY0, this.f18836l, this.f18837m, this.f18838n, this.f18839o, this.f18841q, this.f18842r, this.f18843s, this.f18844t, this.f18840p);
    }

    /* renamed from: c */
    public final C9979Yo1 m8686c(C12912rY0 c12912rY0, long j, long j2, long j3, long j4, Vc2 vc2, C11131gd2 c11131gd2, List list) {
        return new C9979Yo1(this.f18825a, c12912rY0, j2, j3, this.f18829e, this.f18830f, this.f18831g, vc2, c11131gd2, list, this.f18835k, this.f18836l, this.f18837m, this.f18838n, this.f18839o, this.f18841q, j4, j, SystemClock.elapsedRealtime(), this.f18840p);
    }

    /* renamed from: d */
    public final C9979Yo1 m8687d(int i, int i2, boolean z) {
        return new C9979Yo1(this.f18825a, this.f18826b, this.f18827c, this.f18828d, this.f18829e, this.f18830f, this.f18831g, this.f18832h, this.f18833i, this.f18834j, this.f18835k, z, i, i2, this.f18839o, this.f18841q, this.f18842r, this.f18843s, this.f18844t, this.f18840p);
    }

    /* renamed from: e */
    public final C9979Yo1 m8688e(ExoPlaybackException exoPlaybackException) {
        return new C9979Yo1(this.f18825a, this.f18826b, this.f18827c, this.f18828d, this.f18829e, exoPlaybackException, this.f18831g, this.f18832h, this.f18833i, this.f18834j, this.f18835k, this.f18836l, this.f18837m, this.f18838n, this.f18839o, this.f18841q, this.f18842r, this.f18843s, this.f18844t, this.f18840p);
    }

    /* renamed from: f */
    public final C9979Yo1 m8689f(PlaybackParameters playbackParameters) {
        return new C9979Yo1(this.f18825a, this.f18826b, this.f18827c, this.f18828d, this.f18829e, this.f18830f, this.f18831g, this.f18832h, this.f18833i, this.f18834j, this.f18835k, this.f18836l, this.f18837m, this.f18838n, playbackParameters, this.f18841q, this.f18842r, this.f18843s, this.f18844t, this.f18840p);
    }

    /* renamed from: g */
    public final C9979Yo1 m8690g(int i) {
        return new C9979Yo1(this.f18825a, this.f18826b, this.f18827c, this.f18828d, i, this.f18830f, this.f18831g, this.f18832h, this.f18833i, this.f18834j, this.f18835k, this.f18836l, this.f18837m, this.f18838n, this.f18839o, this.f18841q, this.f18842r, this.f18843s, this.f18844t, this.f18840p);
    }

    /* renamed from: h */
    public final C9979Yo1 m8691h(Timeline timeline) {
        return new C9979Yo1(timeline, this.f18826b, this.f18827c, this.f18828d, this.f18829e, this.f18830f, this.f18831g, this.f18832h, this.f18833i, this.f18834j, this.f18835k, this.f18836l, this.f18837m, this.f18838n, this.f18839o, this.f18841q, this.f18842r, this.f18843s, this.f18844t, this.f18840p);
    }

    /* renamed from: j */
    public final long m8692j() {
        long j;
        long j2;
        if (!m8693k()) {
            return this.f18843s;
        }
        do {
            j = this.f18844t;
            j2 = this.f18843s;
        } while (j != this.f18844t);
        return Util.msToUs(Util.usToMs(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.f18839o.speed)));
    }

    /* renamed from: k */
    public final boolean m8693k() {
        return this.f18829e == 3 && this.f18836l && this.f18838n == 0;
    }
}
