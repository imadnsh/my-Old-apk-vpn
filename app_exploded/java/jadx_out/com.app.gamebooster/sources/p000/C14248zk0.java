package p000;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: zk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14248zk0 extends AbstractC0052Am {

    /* renamed from: h */
    public final InterfaceC12783qk0 f61985h;

    /* renamed from: i */
    public final C8168tO f61986i;

    /* renamed from: j */
    public final C14046yV0 f61987j;

    /* renamed from: k */
    public final InterfaceC8308vX f61988k;

    /* renamed from: l */
    public final C1550XO f61989l;

    /* renamed from: m */
    public final boolean f61990m;

    /* renamed from: n */
    public final int f61991n;

    /* renamed from: o */
    public final C8434xO f61992o;

    /* renamed from: p */
    public final long f61993p;

    /* renamed from: q */
    public MediaItem.LiveConfiguration f61994q;

    /* renamed from: r */
    public InterfaceC13416ud2 f61995r;

    /* renamed from: s */
    public MediaItem f61996s;

    static {
        MediaLibraryInfo.registerModule("media3.exoplayer.hls");
    }

    public C14248zk0(MediaItem mediaItem, C8168tO c8168tO, InterfaceC12783qk0 interfaceC12783qk0, C14046yV0 c14046yV0, InterfaceC8308vX interfaceC8308vX, C1550XO c1550xo, C8434xO c8434xO, long j, boolean z, int i) {
        this.f61996s = mediaItem;
        this.f61994q = mediaItem.liveConfiguration;
        this.f61986i = c8168tO;
        this.f61985h = interfaceC12783qk0;
        this.f61987j = c14046yV0;
        this.f61988k = interfaceC8308vX;
        this.f61989l = c1550xo;
        this.f61992o = c8434xO;
        this.f61993p = j;
        this.f61990m = z;
        this.f61991n = i;
    }

    /* renamed from: v */
    public static C13272tk0 m36351v(long j, List list) {
        C13272tk0 c13272tk0 = null;
        for (int i = 0; i < list.size(); i++) {
            C13272tk0 c13272tk02 = (C13272tk0) list.get(i);
            long j2 = c13272tk02.f59921e;
            if (j2 > j || !c13272tk02.f57959l) {
                if (j2 > j) {
                    break;
                }
            } else {
                c13272tk0 = c13272tk02;
            }
        }
        return c13272tk0;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: a */
    public final synchronized MediaItem mo4844a() {
        return this.f61996s;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: b */
    public final synchronized void mo4845b(MediaItem mediaItem) {
        this.f61996s = mediaItem;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: c */
    public final InterfaceC12094mY0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        C13727wY0 c13727wY0 = new C13727wY0(this.f497c.f59770c, 0, c12912rY0);
        C8030rX c8030rX = new C8030rX(this.f498d.f56193c, 0, c12912rY0);
        return new C13109sk0(this.f61985h, this.f61992o, this.f61986i, this.f61995r, this.f61988k, c8030rX, this.f61989l, c13727wY0, c1091qm, this.f61987j, this.f61990m, this.f61991n, (C13451up1) Assertions.checkStateNotNull(this.f501g));
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
        C8434xO c8434xO = this.f61992o;
        C0495HS c0495hs = c8434xO.f60342g;
        if (c0495hs != null) {
            IOException iOException = (IOException) c0495hs.f5795c;
            if (iOException != null) {
                throw iOException;
            }
            HandlerC10611dQ0 handlerC10611dQ0 = (HandlerC10611dQ0) c0495hs.f5794b;
            if (handlerC10611dQ0 != null) {
                int i = handlerC10611dQ0.f43352a;
                IOException iOException2 = handlerC10611dQ0.f43356e;
                if (iOException2 != null && handlerC10611dQ0.f43357f > i) {
                    throw iOException2;
                }
            }
        }
        Uri uri = c8434xO.f60346k;
        if (uri != null) {
            C8365wO c8365wO = (C8365wO) c8434xO.f60339d.get(uri);
            C0495HS c0495hs2 = c8365wO.f59697b;
            IOException iOException3 = (IOException) c0495hs2.f5795c;
            if (iOException3 != null) {
                throw iOException3;
            }
            HandlerC10611dQ0 handlerC10611dQ02 = (HandlerC10611dQ0) c0495hs2.f5794b;
            if (handlerC10611dQ02 != null) {
                int i2 = handlerC10611dQ02.f43352a;
                IOException iOException4 = handlerC10611dQ02.f43356e;
                if (iOException4 != null && handlerC10611dQ02.f43357f > i2) {
                    throw iOException4;
                }
            }
            IOException iOException5 = c8365wO.f59705j;
            if (iOException5 != null) {
                throw iOException5;
            }
        }
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: g */
    public final boolean mo7026g(MediaItem mediaItem) {
        MediaItem mo4844a = mo4844a();
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mo4844a.localConfiguration);
        MediaItem.LocalConfiguration localConfiguration2 = mediaItem.localConfiguration;
        return localConfiguration2 != null && localConfiguration2.uri.equals(localConfiguration.uri) && localConfiguration2.streamKeys.equals(localConfiguration.streamKeys) && Util.areEqual(localConfiguration2.drmConfiguration, localConfiguration.drmConfiguration) && mo4844a.liveConfiguration.equals(mediaItem.liveConfiguration);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        C13109sk0 c13109sk0 = (C13109sk0) interfaceC12094mY0;
        c13109sk0.f57181b.f60340e.remove(c13109sk0);
        for (C9268Lk0 c9268Lk0 : c13109sk0.f57199t) {
            if (c9268Lk0.f8872D) {
                for (C9214Kk0 c9214Kk0 : c9268Lk0.f8914v) {
                    c9214Kk0.m32679g();
                    InterfaceC7815oX interfaceC7815oX = c9214Kk0.f53146h;
                    if (interfaceC7815oX != null) {
                        interfaceC7815oX.mo6569d(c9214Kk0.f53143e);
                        c9214Kk0.f53146h = null;
                        c9214Kk0.f53145g = null;
                    }
                }
            }
            C12620pk0 c12620pk0 = c9268Lk0.f8896d;
            C8365wO c8365wO = (C8365wO) c12620pk0.f55022g.f60339d.get(c12620pk0.f55020e[c12620pk0.f55032q.mo4791o()]);
            if (c8365wO != null) {
                c8365wO.f59706k = false;
            }
            c12620pk0.f55029n = null;
            c9268Lk0.f8902j.m3167P(c9268Lk0);
            c9268Lk0.f8910r.removeCallbacksAndMessages(null);
            c9268Lk0.f8876H = true;
            c9268Lk0.f8911s.clear();
        }
        c13109sk0.f57196q = null;
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: p */
    public final void mo306p(InterfaceC13416ud2 interfaceC13416ud2) {
        this.f61995r = interfaceC13416ud2;
        Looper looper = (Looper) Assertions.checkNotNull(Looper.myLooper());
        C13451up1 c13451up1 = (C13451up1) Assertions.checkStateNotNull(this.f501g);
        InterfaceC8308vX interfaceC8308vX = this.f61988k;
        interfaceC8308vX.mo9252b(looper, c13451up1);
        interfaceC8308vX.prepare();
        C13727wY0 c13727wY0 = new C13727wY0(this.f497c.f59770c, 0, null);
        Uri uri = ((MediaItem.LocalConfiguration) Assertions.checkNotNull(mo4844a().localConfiguration)).uri;
        C8434xO c8434xO = this.f61992o;
        c8434xO.getClass();
        c8434xO.f60343h = Util.createHandlerForCurrentLooper();
        c8434xO.f60341f = c13727wY0;
        c8434xO.f60344i = this;
        C10178am1 c10178am1 = new C10178am1(c8434xO.f60336a.f57682a.createDataSource(), uri, c8434xO.f60337b.mo2368n());
        Assertions.checkState(c8434xO.f60342g == null);
        C0495HS c0495hs = new C0495HS("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        c8434xO.f60342g = c0495hs;
        C1550XO c1550xo = c8434xO.f60338c;
        int i = c10178am1.f20315c;
        c0495hs.m3174X(c10178am1, c8434xO, c1550xo.m8201b(i));
        c13727wY0.m35468h(new YP0(c10178am1.f20314b), i, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
        C8434xO c8434xO = this.f61992o;
        c8434xO.f60346k = null;
        c8434xO.f60347l = null;
        c8434xO.f60345j = null;
        c8434xO.f60349n = C1848C.TIME_UNSET;
        c8434xO.f60342g.m3167P(null);
        c8434xO.f60342g = null;
        HashMap hashMap = c8434xO.f60339d;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((C8365wO) it.next()).f59697b.m3167P(null);
        }
        c8434xO.f60343h.removeCallbacksAndMessages(null);
        c8434xO.f60343h = null;
        hashMap.clear();
        this.f61988k.release();
    }

    /* renamed from: w */
    public final void m36352w(C14086yk0 c14086yk0) {
        long j;
        RU1 ru1;
        long j2;
        long j3;
        long j4;
        boolean z = c14086yk0.f61364p;
        boolean z2 = c14086yk0.f61355g;
        AbstractC12315ns0 abstractC12315ns0 = c14086yk0.f61366r;
        long j5 = c14086yk0.f61369u;
        long j6 = c14086yk0.f61353e;
        int i = c14086yk0.f61352d;
        long j7 = c14086yk0.f61356h;
        long usToMs = z ? Util.usToMs(j7) : C1848C.TIME_UNSET;
        long j8 = (i == 2 || i == 1) ? usToMs : C1848C.TIME_UNSET;
        C8434xO c8434xO = this.f61992o;
        W81 w81 = new W81(25);
        long j9 = 0;
        if (c8434xO.f60348m) {
            C13924xk0 c13924xk0 = c14086yk0.f61370v;
            long j10 = j7 - c8434xO.f60349n;
            boolean z3 = c14086yk0.f61363o;
            long j11 = z3 ? j10 + j5 : -9223372036854775807L;
            long msToUs = c14086yk0.f61364p ? Util.msToUs(Util.getNowUnixTimeMs(this.f61993p)) - (j7 + j5) : 0L;
            long j12 = this.f61994q.targetOffsetMs;
            if (j12 != C1848C.TIME_UNSET) {
                j3 = Util.msToUs(j12);
            } else {
                if (j6 != C1848C.TIME_UNSET) {
                    j2 = j5 - j6;
                } else {
                    j2 = c13924xk0.f60562d;
                    if (j2 == C1848C.TIME_UNSET || c14086yk0.f61362n == C1848C.TIME_UNSET) {
                        j2 = c13924xk0.f60561c;
                        if (j2 == C1848C.TIME_UNSET) {
                            j2 = 3 * c14086yk0.f61361m;
                        }
                    }
                }
                j3 = j2 + msToUs;
            }
            long j13 = j5 + msToUs;
            long constrainValue = Util.constrainValue(j3, msToUs, j13);
            MediaItem.LiveConfiguration liveConfiguration = mo4844a().liveConfiguration;
            boolean z4 = liveConfiguration.minPlaybackSpeed == -3.4028235E38f && liveConfiguration.maxPlaybackSpeed == -3.4028235E38f && c13924xk0.f60561c == C1848C.TIME_UNSET && c13924xk0.f60562d == C1848C.TIME_UNSET;
            MediaItem.LiveConfiguration build = new MediaItem.LiveConfiguration.Builder().setTargetOffsetMs(Util.usToMs(constrainValue)).setMinPlaybackSpeed(z4 ? 1.0f : this.f61994q.minPlaybackSpeed).setMaxPlaybackSpeed(z4 ? 1.0f : this.f61994q.maxPlaybackSpeed).build();
            this.f61994q = build;
            if (j6 == C1848C.TIME_UNSET) {
                j6 = j13 - Util.msToUs(build.targetOffsetMs);
            }
            if (z2) {
                j9 = j6;
            } else {
                C13272tk0 m36351v = m36351v(j6, c14086yk0.f61367s);
                if (m36351v != null) {
                    j4 = m36351v.f59921e;
                } else if (!abstractC12315ns0.isEmpty()) {
                    C13598vk0 c13598vk0 = (C13598vk0) abstractC12315ns0.get(Util.binarySearchFloor((List<? extends Comparable<? super Long>>) abstractC12315ns0, Long.valueOf(j6), true, true));
                    C13272tk0 m36351v2 = m36351v(j6, c13598vk0.f59305m);
                    j4 = m36351v2 != null ? m36351v2.f59921e : c13598vk0.f59921e;
                }
                j9 = j4;
            }
            ru1 = new RU1(j8, usToMs, j11, c14086yk0.f61369u, j10, j9, true, !z3, i == 2 && c14086yk0.f61354f, w81, mo4844a(), this.f61994q);
        } else {
            if (j6 == C1848C.TIME_UNSET || abstractC12315ns0.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && j6 != j5) {
                    j6 = ((C13598vk0) abstractC12315ns0.get(Util.binarySearchFloor((List<? extends Comparable<? super Long>>) abstractC12315ns0, Long.valueOf(j6), true, true))).f59921e;
                }
                j = j6;
            }
            long j14 = c14086yk0.f61369u;
            ru1 = new RU1(j8, usToMs, j14, j14, 0L, j, true, false, true, w81, mo4844a(), null);
        }
        m307q(ru1);
    }
}
