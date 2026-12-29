package p000;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: wO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8365wO implements InterfaceC10447cQ0 {

    /* renamed from: a */
    public final Uri f59696a;

    /* renamed from: b */
    public final C0495HS f59697b = new C0495HS("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* renamed from: c */
    public final InterfaceC0955OJ f59698c;

    /* renamed from: d */
    public C14086yk0 f59699d;

    /* renamed from: e */
    public long f59700e;

    /* renamed from: f */
    public long f59701f;

    /* renamed from: g */
    public long f59702g;

    /* renamed from: h */
    public long f59703h;

    /* renamed from: i */
    public boolean f59704i;

    /* renamed from: j */
    public IOException f59705j;

    /* renamed from: k */
    public boolean f59706k;

    /* renamed from: l */
    public final /* synthetic */ C8434xO f59707l;

    public C8365wO(C8434xO c8434xO, Uri uri) {
        this.f59707l = c8434xO;
        this.f59696a = uri;
        this.f59698c = c8434xO.f60336a.f57682a.createDataSource();
    }

    /* renamed from: b */
    public static boolean m35385b(C8365wO c8365wO, long j) {
        c8365wO.f59703h = SystemClock.elapsedRealtime() + j;
        Uri uri = c8365wO.f59696a;
        C8434xO c8434xO = c8365wO.f59707l;
        if (!uri.equals(c8434xO.f60346k)) {
            return false;
        }
        List list = c8434xO.f60345j.f2181e;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            C8365wO c8365wO2 = (C8365wO) Assertions.checkNotNull((C8365wO) c8434xO.f60339d.get(((C8728Bk0) list.get(i)).f1260a));
            if (elapsedRealtime > c8365wO2.f59703h) {
                Uri uri2 = c8365wO2.f59696a;
                c8434xO.f60346k = uri2;
                c8365wO2.m35389g(c8434xO.m35747c(uri2));
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: a */
    public final void mo4484a(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, boolean z) {
        C10178am1 c10178am1 = (C10178am1) interfaceC10774eQ0;
        long j3 = c10178am1.f20313a;
        Uri uri = c10178am1.f20316d.f6153c;
        YP0 yp0 = new YP0(j2);
        C8434xO c8434xO = this.f59707l;
        c8434xO.f60338c.getClass();
        c8434xO.f60341f.m35462b(yp0, 4, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
    }

    /* renamed from: c */
    public final Uri m35386c() {
        C14086yk0 c14086yk0 = this.f59699d;
        Uri uri = this.f59696a;
        if (c14086yk0 != null) {
            C13924xk0 c13924xk0 = c14086yk0.f61370v;
            if (c13924xk0.f60559a != C1848C.TIME_UNSET || c13924xk0.f60563e) {
                Uri.Builder buildUpon = uri.buildUpon();
                C14086yk0 c14086yk02 = this.f59699d;
                if (c14086yk02.f61370v.f60563e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c14086yk02.f61359k + c14086yk02.f61366r.size()));
                    C14086yk0 c14086yk03 = this.f59699d;
                    if (c14086yk03.f61362n != C1848C.TIME_UNSET) {
                        AbstractC12315ns0 abstractC12315ns0 = c14086yk03.f61367s;
                        int size = abstractC12315ns0.size();
                        if (!abstractC12315ns0.isEmpty() && ((C13272tk0) AbstractC13032sC2.m34149C(abstractC12315ns0)).f57960m) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                C13924xk0 c13924xk02 = this.f59699d.f61370v;
                if (c13924xk02.f60559a != C1848C.TIME_UNSET) {
                    buildUpon.appendQueryParameter("_HLS_skip", c13924xk02.f60560b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    /* renamed from: d */
    public final void m35387d(boolean z) {
        m35389g(z ? m35386c() : this.f59696a);
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: e */
    public final void mo4486e(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2) {
        C10178am1 c10178am1 = (C10178am1) interfaceC10774eQ0;
        AbstractC8836Dk0 abstractC8836Dk0 = (AbstractC8836Dk0) c10178am1.f20318f;
        Uri uri = c10178am1.f20316d.f6153c;
        YP0 yp0 = new YP0(j2);
        if (abstractC8836Dk0 instanceof C14086yk0) {
            m35390h((C14086yk0) abstractC8836Dk0, yp0);
            this.f59707l.f60341f.m35464d(yp0, 4, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        } else {
            ParserException createForMalformedManifest = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
            this.f59705j = createForMalformedManifest;
            this.f59707l.f60341f.m35466f(yp0, 4, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET, createForMalformedManifest, true);
        }
        this.f59707l.f60338c.getClass();
    }

    /* renamed from: f */
    public final void m35388f(Uri uri) {
        C8434xO c8434xO = this.f59707l;
        C10178am1 c10178am1 = new C10178am1(this.f59698c, uri, c8434xO.f60337b.mo2367a(c8434xO.f60345j, this.f59699d));
        C1550XO c1550xo = c8434xO.f60338c;
        int i = c10178am1.f20315c;
        this.f59697b.m3174X(c10178am1, this, c1550xo.m8201b(i));
        c8434xO.f60341f.m35468h(new YP0(c10178am1.f20314b), i, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
    }

    /* renamed from: g */
    public final void m35389g(Uri uri) {
        this.f59703h = 0L;
        if (this.f59704i) {
            return;
        }
        C0495HS c0495hs = this.f59697b;
        if (c0495hs.m3160I() || ((IOException) c0495hs.f5795c) != null) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f59702g;
        if (elapsedRealtime >= j) {
            m35388f(uri);
        } else {
            this.f59704i = true;
            this.f59707l.f60343h.postDelayed(new RunnableC1614YN(1, this, uri), j - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m35390h(p000.C14086yk0 r71, p000.YP0 r72) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8365wO.m35390h(yk0, YP0):void");
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: s */
    public final XP0 mo4494s(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, IOException iOException, int i) {
        XP0 xp0 = C0495HS.f5790h;
        C10178am1 c10178am1 = (C10178am1) interfaceC10774eQ0;
        long j3 = c10178am1.f20313a;
        int i2 = c10178am1.f20315c;
        Uri uri = c10178am1.f20316d.f6153c;
        YP0 yp0 = new YP0(j2);
        boolean z = uri.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof HlsPlaylistParser$DeltaUpdateException;
        C8434xO c8434xO = this.f59707l;
        if (z || z2) {
            int i3 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).f21181d : Integer.MAX_VALUE;
            if (z2 || i3 == 400 || i3 == 503) {
                this.f59702g = SystemClock.elapsedRealtime();
                m35387d(false);
                ((C13727wY0) Util.castNonNull(c8434xO.f60341f)).m35466f(yp0, i2, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET, iOException, true);
                return xp0;
            }
        }
        C6454dm c6454dm = new C6454dm(iOException, i, 10);
        Iterator it = c8434xO.f60340e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((InterfaceC8998Gk0) it.next()).mo2786e(this.f59696a, c6454dm, false);
        }
        C1550XO c1550xo = c8434xO.f60338c;
        if (z3) {
            c1550xo.getClass();
            long m8200c = C1550XO.m8200c(c6454dm);
            xp0 = m8200c != C1848C.TIME_UNSET ? new XP0(0, m8200c, false) : C0495HS.f5791i;
        }
        int i4 = xp0.f17643a;
        boolean z4 = i4 == 0 || i4 == 1;
        c8434xO.f60341f.m35466f(yp0, i2, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET, iOException, !z4);
        if (!z4) {
            c1550xo.getClass();
        }
        return xp0;
    }
}
