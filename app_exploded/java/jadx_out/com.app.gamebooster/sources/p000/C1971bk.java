package p000;

import android.media.AudioTrack;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import java.lang.reflect.Method;

/* renamed from: bk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1971bk {

    /* renamed from: A */
    public long f21981A;

    /* renamed from: B */
    public long f21982B;

    /* renamed from: C */
    public long f21983C;

    /* renamed from: D */
    public long f21984D;

    /* renamed from: E */
    public boolean f21985E;

    /* renamed from: F */
    public long f21986F;

    /* renamed from: G */
    public long f21987G;

    /* renamed from: H */
    public boolean f21988H;

    /* renamed from: I */
    public long f21989I;

    /* renamed from: J */
    public Clock f21990J;

    /* renamed from: a */
    public final C7466jN f21991a;

    /* renamed from: b */
    public final long[] f21992b;

    /* renamed from: c */
    public AudioTrack f21993c;

    /* renamed from: d */
    public int f21994d;

    /* renamed from: e */
    public int f21995e;

    /* renamed from: f */
    public C1775ak f21996f;

    /* renamed from: g */
    public int f21997g;

    /* renamed from: h */
    public boolean f21998h;

    /* renamed from: i */
    public long f21999i;

    /* renamed from: j */
    public float f22000j;

    /* renamed from: k */
    public boolean f22001k;

    /* renamed from: l */
    public long f22002l;

    /* renamed from: m */
    public long f22003m;

    /* renamed from: n */
    public Method f22004n;

    /* renamed from: o */
    public long f22005o;

    /* renamed from: p */
    public boolean f22006p;

    /* renamed from: q */
    public boolean f22007q;

    /* renamed from: r */
    public long f22008r;

    /* renamed from: s */
    public long f22009s;

    /* renamed from: t */
    public long f22010t;

    /* renamed from: u */
    public long f22011u;

    /* renamed from: v */
    public long f22012v;

    /* renamed from: w */
    public int f22013w;

    /* renamed from: x */
    public int f22014x;

    /* renamed from: y */
    public long f22015y;

    /* renamed from: z */
    public long f22016z;

    public C1971bk(C7466jN c7466jN) {
        this.f21991a = (C7466jN) Assertions.checkNotNull(c7466jN);
        try {
            this.f22004n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f21992b = new long[10];
        this.f21990J = Clock.DEFAULT;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0235 A[Catch: Exception -> 0x024e, TRY_LEAVE, TryCatch #0 {Exception -> 0x024e, blocks: (B:53:0x020b, B:55:0x0235), top: B:52:0x020b }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m10712a(boolean r27) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1971bk.m10712a(boolean):long");
    }

    /* renamed from: b */
    public final long m10713b() {
        long elapsedRealtime = this.f21990J.elapsedRealtime();
        if (this.f22015y != C1848C.TIME_UNSET) {
            if (((AudioTrack) Assertions.checkNotNull(this.f21993c)).getPlayState() == 2) {
                return this.f21981A;
            }
            return Math.min(this.f21982B, this.f21981A + Util.durationUsToSampleCount(Util.getMediaDurationForPlayoutDuration(Util.msToUs(elapsedRealtime) - this.f22015y, this.f22000j), this.f21997g));
        }
        if (elapsedRealtime - this.f22009s >= 5) {
            int playState = ((AudioTrack) Assertions.checkNotNull(this.f21993c)).getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = r2.getPlaybackHeadPosition() & 4294967295L;
                if (this.f21998h) {
                    if (playState == 2 && playbackHeadPosition == 0) {
                        this.f22012v = this.f22010t;
                    }
                    playbackHeadPosition += this.f22012v;
                }
                if (Util.SDK_INT <= 29) {
                    if (playbackHeadPosition != 0 || this.f22010t <= 0 || playState != 3) {
                        this.f22016z = C1848C.TIME_UNSET;
                    } else if (this.f22016z == C1848C.TIME_UNSET) {
                        this.f22016z = elapsedRealtime;
                    }
                }
                long j = this.f22010t;
                if (j > playbackHeadPosition) {
                    if (this.f21988H) {
                        this.f21989I += j;
                        this.f21988H = false;
                    } else {
                        this.f22011u++;
                    }
                }
                this.f22010t = playbackHeadPosition;
            }
            this.f22009s = elapsedRealtime;
        }
        return this.f22010t + this.f21989I + (this.f22011u << 32);
    }

    /* renamed from: c */
    public final boolean m10714c(long j) {
        if (j <= Util.durationUsToSampleCount(m10712a(false), this.f21997g)) {
            return this.f21998h && ((AudioTrack) Assertions.checkNotNull(this.f21993c)).getPlayState() == 2 && m10713b() == 0;
        }
        return true;
    }

    /* renamed from: d */
    public final void m10715d() {
        this.f22002l = 0L;
        this.f22014x = 0;
        this.f22013w = 0;
        this.f22003m = 0L;
        this.f21984D = 0L;
        this.f21987G = 0L;
        this.f22001k = false;
    }
}
